import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.AbstractButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.text.JTextComponent;
import week_05.*;

/**
 * Công cụ chụp ảnh minh chứng LAB14 (KHÔNG thuộc bài nộp của đề): điều khiển các form Swing thật
 * (nhập chữ, bấm nút bằng doClick) và báo tên "cảnh" qua tệp C:\tools\stage.txt; phía máy thật chụp màn hình
 * máy ảo bằng VBoxManage rồi ghi C:\tools\ack.txt để harness đi tiếp. Mật khẩu SQL đọc từ tệp tạm C:\tools\lab.pwd.
 */
public class Lab14Harness {

    static int n = 0;
    static final Path STAGE = Path.of("C:/tools/stage.txt"), ACK = Path.of("C:/tools/ack.txt");

    static void signal(String name) throws Exception {
        Thread.sleep(500);
        n++;
        Files.writeString(STAGE, n + ":" + name);
        while (true) {
            try {
                if (Files.exists(ACK) && Files.readString(ACK).trim().equals(String.valueOf(n))) {
                    break;
                }
            } catch (Exception ignore) {
            }
            Thread.sleep(300);
        }
    }

    static Object get(Object o, String field) throws Exception {
        Field f = o.getClass().getDeclaredField(field);
        f.setAccessible(true);
        return f.get(o);
    }

    static void edt(Runnable r) throws Exception {
        SwingUtilities.invokeAndWait(r);
    }

    static void text(Object form, String field, String value) throws Exception {
        JTextComponent t = (JTextComponent) get(form, field);
        edt(() -> t.setText(value));
    }

    static String read(Object form, String field) throws Exception {
        return ((JTextComponent) get(form, field)).getText();
    }

    static void click(Object form, String field, int waitMs) throws Exception {
        AbstractButton b = (AbstractButton) get(form, field);
        SwingUtilities.invokeLater(b::doClick);
        Thread.sleep(waitMs);
    }

    static JFrame show(JFrame f, int x, int y) throws Exception {
        edt(() -> {
            f.setLocation(x, y);
            f.setVisible(true);
            f.toFront();
        });
        Thread.sleep(600);
        return f;
    }

    static JDialog dialog() throws Exception {
        for (int i = 0; i < 40; i++) {
            for (Window w : Window.getWindows()) {
                if (w instanceof JDialog d && d.isShowing()) {
                    return d;
                }
            }
            Thread.sleep(250);
        }
        throw new IllegalStateException("không thấy hộp thoại");
    }

    static void closeDialog(JDialog d) throws Exception {
        AbstractButton ok = find(d, AbstractButton.class);
        SwingUtilities.invokeLater(ok::doClick);
        Thread.sleep(500);
    }

    @SuppressWarnings("unchecked")
    static <T> T find(Container c, Class<T> type) {
        for (Component k : c.getComponents()) {
            if (type.isInstance(k)) {
                return (T) k;
            }
            if (k instanceof Container cc) {
                T r = find(cc, type);
                if (r != null) {
                    return r;
                }
            }
        }
        return null;
    }

    static void chooser(Object form, String button, String file, String stage) throws Exception {
        click(form, button, 900);
        JDialog d = dialog();
        JFileChooser fc = find(d, JFileChooser.class);
        edt(() -> {
            fc.setCurrentDirectory(new java.io.File(file).getParentFile());
            fc.setSelectedFile(new java.io.File(file));
        });
        signal(stage);
        SwingUtilities.invokeLater(fc::approveSelection);
        Thread.sleep(700);
    }

    static void error(Object form, String button, String stage) throws Exception {
        click(form, button, 400);
        JDialog d = dialog();
        signal(stage);
        closeDialog(d);
    }

    public static void main(String[] a) throws Exception {
        String pwd = Files.readString(Path.of("C:/tools/lab.pwd"), StandardCharsets.UTF_8).trim();
        Path work = Path.of("C:/BaoMat/data");
        Files.createDirectories(work);
        Files.deleteIfExists(work.resolve("hopdong.txt"));
        Files.deleteIfExists(work.resolve("hopdong.txt.sha256"));
        Files.deleteIfExists(work.resolve("lab5_certificate.pem.txt"));
        Files.deleteIfExists(ACK);
        Files.deleteIfExists(STAGE);

        // Menu
        frm_Menu menu = (frm_Menu) show(new frm_Menu(), 300, 60);
        signal("06_menu");

        // Kết nối SQL
        frm_KetNoiSQL kn = (frm_KetNoiSQL) show(new frm_KetNoiSQL(), 280, 140);
        signal("00_ketnoi_a_form");
        text(kn, "txt_server", "10.0.2.2");
        text(kn, "txt_password", "SaiMatKhau!1");
        click(kn, "btn_test", 3000);
        signal("00_ketnoi_b_sai_mat_khau");
        text(kn, "txt_password", pwd);
        click(kn, "btn_test", 3000);
        signal("00_ketnoi_c_thanh_cong");
        edt(() -> kn.dispose());

        // 5.1 MD5
        frm_MD5 md5 = (frm_MD5) show(new frm_MD5(), 300, 100);
        text(md5, "txt_plaintext", "abc");
        click(md5, "btn_md5", 1500);
        signal("01_md5_a_abc");
        text(md5, "txt_plaintext", "abd");
        click(md5, "btn_md5", 1500);
        signal("01_md5_b_abd");
        text(md5, "txt_plaintext", "");
        click(md5, "btn_md5", 1500);
        signal("01_md5_c_chuoi_rong");
        text(md5, "txt_plaintext", "Hợp đồng số 01/2026. Bên A trả cho bên B 10.000.000 đồng. Văn bản dài hơn một dòng để kiểm tra độ dài kết quả vẫn cố định 32 ký tự HEX, bất kể đầu vào ngắn hay dài.");
        click(md5, "btn_md5", 1500);
        signal("01_md5_d_van_ban_dai");
        edt(() -> md5.dispose());

        // 5.2 SHA
        frm_SHA sha = (frm_SHA) show(new frm_SHA(), 300, 80);
        text(sha, "txt_plaintext", "abc");
        click(sha, "btn_sha", 2000);
        signal("02_sha_a_abc");
        text(sha, "txt_plaintext", "abd");
        click(sha, "btn_sha", 2000);
        signal("02_sha_b_abd");
        text(sha, "txt_plaintext", "Nguyễn Văn Sang – An toàn thông tin");
        click(sha, "btn_sha", 2000);
        signal("02_sha_c_tieng_viet");
        edt(() -> sha.dispose());

        // 5.3 File Hash
        Path hd = work.resolve("hopdong.txt");
        String goc = "Hợp đồng số 01/2026. Bên A trả cho bên B 10.000.000 đồng.";
        Files.writeString(hd, goc, StandardCharsets.UTF_8);
        frm_FileHash fh = (frm_FileHash) show(new frm_FileHash(), 280, 140);
        signal("03_filehash_a_form_trong");
        chooser(fh, "btn_choose", hd.toString(), "03_filehash_b_hop_thoai_chon_tep");
        click(fh, "btn_hash", 1500);
        signal("03_filehash_c_file_hash");
        click(fh, "btn_save", 800);
        click(fh, "btn_verify", 800);
        signal("03_filehash_d_match");
        Files.writeString(hd, goc.replace("10.000.000", "90.000.000"), StandardCharsets.UTF_8);
        click(fh, "btn_verify", 800);
        signal("03_filehash_e_mismatch_sua_1_chu_so");
        Files.writeString(hd, goc, StandardCharsets.UTF_8);
        click(fh, "btn_verify", 800);
        signal("03_filehash_f_tra_lai_match");
        edt(() -> fh.dispose());

        // 5.4 X.509
        frm_SSL ssl = (frm_SSL) show(new frm_SSL(), 300, 20);
        signal("04_ssl_a_form");
        click(ssl, "btn_generate", 3000);
        signal("04_ssl_b_da_tao");
        chooser(ssl, "btn_save", work.resolve("lab5_certificate.pem.txt").toString(), "04_ssl_c_hop_thoai_luu");
        signal("04_ssl_d_da_luu");
        text(ssl, "txt_cn", "");
        error(ssl, "btn_generate", "04_ssl_e_cn_trong");
        text(ssl, "txt_cn", "lab5.local");
        edt(() -> ssl.dispose());

        // 5.5 BCrypt
        frm_BCrypt bc = (frm_BCrypt) show(new frm_BCrypt(), 300, 120);
        text(bc, "txt_password", "MatKhau@123");
        click(bc, "btn_hash", 1500);
        signal("05_bcrypt_a_hash_lan_1");
        click(bc, "btn_hash", 1500);
        signal("05_bcrypt_b_hash_lan_2_khac");
        click(bc, "btn_verify", 600);
        signal("05_bcrypt_c_verify_dung");
        text(bc, "txt_password", "MatKhau@124");
        click(bc, "btn_verify", 600);
        signal("05_bcrypt_d_verify_sai");
        text(bc, "txt_password", "123");
        error(bc, "btn_hash", "05_bcrypt_e_mat_khau_ngan");
        text(bc, "txt_password", "MatKhau@123");
        text(bc, "txt_user", "sinhvien01");
        click(bc, "btn_register", 2500);
        signal("05_bcrypt_f_register_sql");
        click(bc, "btn_login", 2500);
        signal("05_bcrypt_g_login_dung");
        text(bc, "txt_password", "MatKhau@999");
        click(bc, "btn_login", 2500);
        signal("05_bcrypt_h_login_sai");
        text(bc, "txt_password", "MatKhau@123");
        error(bc, "btn_register", "05_bcrypt_i_trung_username");
        edt(() -> bc.dispose());

        // Lịch sử + 7 form từ menu
        frm_LichSu ls = (frm_LichSu) show(new frm_LichSu(), 230, 120);
        signal("07_lichsu");
        edt(() -> ls.dispose());
        for (String b : new String[]{"btn_md5", "btn_sha", "btn_file", "btn_ssl", "btn_bcrypt", "btn_sql", "btn_history"}) {
            click(menu, b, 1200);
        }
        int i = 0;
        for (Window w : Window.getWindows()) {
            if (w instanceof JFrame f && f.isShowing() && f != menu) {
                int k = i++;
                edt(() -> {
                    f.setLocation(20 + k * 60, 20 + k * 55);
                    f.toFront();
                });
            }
        }
        Thread.sleep(800);
        edt(() -> menu.toFront());
        signal("06_menu_mo_du_7_form");
        signal("DONE");
        System.exit(0);
    }
}
