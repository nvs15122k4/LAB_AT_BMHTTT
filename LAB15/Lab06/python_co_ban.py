# Python co ban: bien, dieu kien, vong lap, ham, tu dien, ngoai le
ten_bai = "Lab 6 - Python co ban"
cong = 8080
print("Bai:", ten_bai)
print("Cong:", cong)

duong_dan = "/admin"
if duong_dan == "/":
    print("Day la trang chu")
elif duong_dan == "/admin":
    print("Day la trang quan tri")
else:
    print("Khong tim thay trang")

for so_cong in [80, 443, cong]:
    print("Kiem tra cong", so_cong)


def chao(ten):
    return "Xin chao " + ten


print(chao("sinh vien"))

trang = {"/": "Trang chu", "/admin": "Trang quan tri"}
for k, v in trang.items():
    print(k, "->", v)

try:
    so = int("abc")
except ValueError:
    print("Loi: 'abc' khong phai so nguyen")
finally:
    print("Het phan thu ngoai le")
