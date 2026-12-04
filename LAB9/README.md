# LAB9 – Remote DNS Cache Poisoning (Kaminsky Attack) trên pfSense

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Tên lab** | Lab 9 – Remote DNS Cache Poisoning / Kaminsky Attack (kế thừa mô hình DNSLAB của Lab8, tách ATTACKER ra mạng riêng) |
| **Ngày thực hành** | 04/12/2026 |

> Lưu ý: bộ tài liệu gốc do giảng viên cấp ghi nhãn thư mục là "LAB10" (`LAB10_HuongDan.docx`, biến `ZONE='example.lab10.test.'`...) nhưng theo xác nhận của sinh viên đây là nội dung **Lab 9** thực tế của học phần — tên biến/domain nội bộ trong script giữ nguyên "lab10" để không phải sửa lại toàn bộ script gốc, không ảnh hưởng đến bản chất bài thực hành.

## Mục tiêu

- Phân biệt **Local DNS spoofing** (Lab8 – attacker nằm chung mạng DNSLAB, có thể sniff) với **Remote DNS cache poisoning / Kaminsky attack** (attacker bị cô lập hoàn toàn khỏi DNSLAB bởi pfSense, không sniff được transaction ID).
- Quan sát vai trò của Transaction ID (TXID), UDP source port cố định, cơ chế cache và bản ghi NS/glue trong quá trình poisoning off-path.
- Thực hiện race-condition tấn công: attacker gửi hàng loạt "đoán" TXID (qua relay mô phỏng, không flood 65.536 gói thật) để thắng cuộc đua với phản hồi hợp lệ bị trễ (delay 3s).
- Đầu độc cache của **vulnerable resolver** (cố định source port 33333) khiến mọi truy vấn tiếp theo cho `example.lab10.test` bị chuyển hướng sang NS giả do attacker kiểm soát.
- Kiểm chứng hậu quả: Victim (không hề tương tác với attacker) bị redirect sang web giả; khôi phục BIND9 và phân tích hardening (random source port, DNSSEC, 0x20 encoding...).

## Mô hình mạng đã dựng (VirtualBox, qua `VBoxManage` + console pfSense)

| VM | Vai trò | Network / IP |
|---|---|---|
| `LAB9-pfSense` | Firewall — **cài lại mới hoàn toàn** cho Lab9 (không dùng chung root password với Lab8) | WAN=NAT, MGMT=hostonly vboxnet0 (`192.168.56.254/24`), DNSLAB=intnet "dns-lab" (`10.9.0.1/24`), DMZSIM=intnet "dmz-sim" (`172.16.6.1/24`), **ATTACKNET=intnet "attack-net" (`10.10.0.1/24`, không Upstream Gateway)** |
| `LAB8-DNS-SERVER` | BIND9 (baseline) → **vulnerable resolver** (`vuln_resolver_lab10.py`, pha tấn công) | `10.9.0.10/24` trên "dns-lab" |
| `LAB8-VICTIM` | Máy nạn nhân, không đổi gì so với Lab8 | `10.9.0.100/24` trên "dns-lab", DNS=10.9.0.10 |
| `LAB8-APPTEST-DMZ` | AUTH-DNS hợp lệ + **race-relay harness UDP/5300** (`auth_dns_relay_lab10.py`) | `172.16.6.20/24` trên "dmz-sim" |
| `LAB8-ATTACKER-Kali` | Kali — **chuyển hẳn từ DNSLAB sang ATTACKNET**, không còn kết nối trực tiếp tới DNSLAB | `10.10.0.200/24` trên **"attack-net"** (NIC2 đổi từ "dns-lab"), evil authoritative DNS + fake web (`evil_dns_lab10.py` + `http.server`) |

pfSense `LAB9-pfSense` được **cài mới hoàn toàn** bằng console installer (vì không còn nhớ root password của `LAB8-pfSense` cũ — theo quyết định của sinh viên là cài lại thay vì reset password, xem ảnh `evidence/00-boot.png` → `evidence/37-pfsense-ready.png`), gán `em0..em4` = WAN/MGMT/DNSLAB/DMZSIM/ATTACKNET, bật SSH console để script hoá phần cấu hình firewall qua `pfSsh.php`/PHP shell (`scripts/pfsense_firewall_rules_lab9.php`) đúng theo `resources/05_PFSENSE/firewall_policy_matrix.csv`.

## Scripts & tài nguyên

| File | Chạy trên | Nội dung |
|---|---|---|
| `scripts/pfsense_firewall_rules_lab9.php` | pfSense (PHP shell, option 8 → `/bin/sh` → `php -f`) | Thêm 12 firewall rule (pass + block/log) đúng `firewall_policy_matrix.csv` cho OPT1 (DNSLAB) và OPT3 (ATTACKNET) |
| `scripts/kali_network_setup.sh` | Kali | Đổi NIC2 từ "dns-lab" sang "attack-net", đặt IP tĩnh `10.10.0.200/24` qua `nmcli`, `setcap` cho phép bind port 53 không cần root |
| `scripts/routes_setup.sh` | DNS-SERVER / VICTIM / Kali | Static route bổ sung giữa DNSLAB ↔ ATTACKNET ↔ DMZSIM (vì OPT1/OPT3 không đặt Upstream Gateway nên pfSense không tự quảng bá route) |
| `resources/` | — | Trọn bộ tài nguyên gốc của đề (01_DNS_SERVER…07_REPORT) |
| `resources/01_DNS_SERVER/vuln_resolver_lab10.py` | DNS-SERVER | Resolver dễ tổn thương: forward port cố định `33333`, chỉ nhận client trong `{10.9.0.100, 10.10.0.200}`, cache NS/glue referral không kiểm tra TXID nguồn một cách an toàn |
| `resources/04_AUTH_DNS_RELAY/auth_dns_relay_lab10.py` | APPTEST-DMZ | AUTH-DNS hợp lệ (trả lời tức thì cho `www...`) **+ race harness UDP/5300**: nhận batch khoảng TXID từ attacker, nếu trúng TXID của truy vấn đang "pending" (trễ 3s) thì gửi NS referral giả trước |
| `resources/03_ATTACKER/evil_dns_lab10.py` | Kali | DNS authoritative giả cho `example.lab10.test`, trả A = chính nó cho mọi tên |
| `resources/03_ATTACKER/kaminsky_remote_lab10.py` | Kali | Kịch bản tấn công: trigger truy vấn tên ngẫu nhiên, gửi các khoảng TXID 0–65535 (bước 4096) tới relay, xác minh kết quả |

## Sự cố kỹ thuật đáng chú ý khi thực hành

1. **Quên mật khẩu root pfSense cũ (Lab8)** → quyết định **xóa và cài lại mới hoàn toàn** `LAB9-pfSense` từ ISO thay vì vào chế độ console reset password, để có một pfSense "sạch" đúng tinh thần "cài mới cho Lab9" theo yêu cầu đã trao đổi.
2. **`example.lab10.test` không resolve được qua BIND9 forward zone**: ban đầu nhầm tưởng cần thêm `zone "example.lab10.test" {type forward;...}` vào BIND9 để test baseline, nhưng mọi dig đều timeout. Nguyên nhân: `auth_dns_relay_lab10.py` **lọc cứng** chỉ chấp nhận gói đến từ `(10.9.0.10, port 33333)` — tức domain này **chỉ thiết kế để hoạt động qua `vuln_resolver_lab10.py`** (forward bằng port cố định 33333), không phải qua BIND9 (dùng port ngẫu nhiên). Baseline hợp lệ của BIND9 chỉ cần kiểm chứng trên zone gốc `lab9.test`.
3. **Guestcontrol backgrounding không ổn định (~50% thất bại)**: mẫu lệnh `echo PASS | sudo -S cmd ... < /dev/null &` thỉnh thoảng không khởi chạy được tiến trình nền (log file không được tạo) do tranh chấp giữa pipe stdin và redirect `< /dev/null`, và cache `sudo -S -v` không phải lúc nào cũng được giữ giữa các lần gọi `VBoxManage guestcontrol run` riêng biệt. **Khắc phục triệt để**: dùng `setcap cap_net_bind_service=+ep` cho `python3` trên DNS-SERVER/APPTEST-DMZ/Kali để các script bind port 53 **không cần sudo**, loại bỏ hoàn toàn nguồn gây lỗi.
4. **Thiếu static route DNSLAB ↔ ATTACKNET**: vì OPT1/OPT3 trên pfSense cố tình **không đặt Upstream Gateway** (đúng yêu cầu đề, để attacker không có đường "mặc định" nào ngoài rule tường lửa), nên DNS-SERVER/VICTIM/Kali không tự biết route chéo sang mạng kia dù firewall đã pass. Phải khai báo tay bằng `ip route add ... via <OPT-IP>` (xem `scripts/routes_setup.sh`) — route này không mở thêm quyền gì, gói tin vẫn bị áp đúng `firewall_policy_matrix.csv`.

## Các phần đã thực hiện và kết quả

| Phần | Kết quả | Ghi chú | Bằng chứng |
|---|---|---|---|
| Cài mới pfSense (console installer, UFS/GPT) | **PASS** | Copyright→Install→Auto(UFS)→Entire Disk→GPT→Commit→Reboot | `evidence/00-boot.png` … `07.png` |
| Gán 5 interface (WAN/LAN-MGMT/OPT1-DNSLAB/OPT2-DMZSIM/OPT3-ATTACKNET) + đặt IP tĩnh | **PASS** | `em0..em4`; MGMT `192.168.56.254/24`, DNSLAB `10.9.0.1/24`, DMZSIM `172.16.6.1/24`, ATTACKNET `10.10.0.1/24`, không DHCP, không Upstream Gateway cho OPT | `evidence/09-boot2.png` … `34-opt3done.png` |
| Bật SSH console, áp 12 firewall rule theo policy matrix qua PHP shell | **PASS** | `RULES_APPLIED:12`, ghi vào `config.xml` qua `write_config()`+`filter_configure()` | `evidence/35-sshd.png`, `evidence/37-pfsense-ready.png`, `scripts/pfsense_firewall_rules_lab9.php` |
| Chuyển Kali sang ATTACKNET 10.10.0.200/24, cách ly khỏi DNSLAB | **PASS** | NIC2 đổi intnet "dns-lab"→"attack-net" qua `VBoxManage modifyvm`, IP tĩnh qua `nmcli` | — |
| Baseline: BIND9 phân giải `lab9.test` bình thường | **PASS** | `dig @10.9.0.10 ns.lab9.test` → `10.9.0.10` | `evidence/41-dns-baseline.png` |
| Baseline: Victim phân giải `www.example.lab10.test` qua vulnerable resolver → đúng AUTH-DNS hợp lệ (`172.16.6.10`) | **PASS** | Trước khi bị đầu độc, upstream vẫn là `172.16.6.20` | `evidence/45-victim-baseline.png` |
| **Tấn công Kaminsky**: trigger + gửi batch TXID 0–65535 (bước 4096) qua relay UDP/5300 | **PASS** | `[HIT] batch 61440-65535 contains txid=61472` → forged delegation thắng cuộc đua trước phản hồi hợp lệ (trễ 3s) | `evidence/52-kali-attack-run.png` |
| Xác nhận cache resolver bị đầu độc | **PASS** | `[CACHE] delegation poisoned: example.lab10.test. NS ns.evil.example.lab10.test. -> 10.10.0.200` | `evidence/48-dnsserver-poisoned-log.png` |
| Hậu quả trên Victim (hoàn toàn thụ động, không hề liên lạc với attacker) | **PASS** | `dig www.example.lab10.test` → `10.10.0.200`; `curl http://10.10.0.200/` → nhận đúng trang giả "LAB 10 - DNS Cache Poisoning Demonstration" | `evidence/47-victim-poisoned.png` |
| Xác nhận phía attacker (log evil-DNS + log HTTP) | **PASS** | `http.log`: `10.9.0.100 - - "GET / HTTP/1.1" 200` — đúng IP Victim, chứng minh redirect xảy ra hoàn toàn qua DNS, Victim không bị can thiệp trực tiếp | `evidence/53-kali-logs.png` |
| Khôi phục | **PASS** | Dừng `evil_dns`/`http.server`/`auth_dns_relay`/`vuln_resolver`; khởi động lại BIND9 (`systemctl start bind9`), `rndc flush`; xác nhận `lab9.test` phân giải lại bình thường | — |
| Hardening (phân tích) | **Đã phân tích, chưa áp dụng patch** | Khuyến nghị: random UDP source port (RFC 5452) thay vì cố định 33333, bật DNSSEC validation cho các zone đã ký, 0x20-encoding qname, giảm TTL referral đáng ngờ | — |

### Phân tích nguyên nhân gốc (root cause)

Cuộc tấn công thành công vì **vulnerable resolver cố định source port upstream = 33333**: điều này loại bỏ một trong hai "bí mật" mà attacker off-path (không sniff được) cần đoán để giả mạo phản hồi DNS hợp lệ — chỉ còn phải đoán **Transaction ID (16-bit, 65536 khả năng)**. Kết hợp với kỹ thuật Kaminsky (ép resolver tra cứu các tên ngẫu nhiên không cache được `r<random>.example.lab10.test`, mỗi lần tạo cơ hội đua mới) và việc AUTH-DNS hợp lệ bị làm trễ nhân tạo 3 giây (mô phỏng độ trễ mạng/tải cao), attacker có đủ thời gian để gửi các gói giả mạo (ở đây mô phỏng qua relay harness thay vì gửi 65.536 gói UDP thật) bao trùm toàn bộ không gian TXID trước khi phản hồi thật tới nơi. Vì resolver chấp nhận bản ghi NS+glue giả trong phần Authority/Additional của phản hồi đầu tiên khớp TXID, toàn bộ zone `example.lab10.test` bị "ủy quyền" sang NS giả — mọi truy vấn sau đó (kể cả từ các client khác như Victim) đều bị redirect mà không cần tấn công lại.

Chi tiết từng bước, phân tích 10 câu hỏi và ảnh chụp console đầy đủ: xem thư mục `evidence/` (54 ảnh, `evidence_sha256.csv` để đối chiếu toàn vẹn).
