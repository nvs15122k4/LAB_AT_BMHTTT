-- Chạy bằng tài khoản quản trị sau khi chạy 01_Tao_CSDL.sql.
-- Mật khẩu KHÔNG ghi trong tệp: truyền qua biến sqlcmd, ví dụ
--   sqlcmd -v LAB_PWD="<mật khẩu lab>" -i 02_Tao_User_SQL.sql
-- (script mẫu của đề ghi sẵn mật khẩu, nhưng yeucau.txt/quy tắc nộp bài cấm đưa mật khẩu vào mã nộp)
USE master;
GO
IF NOT EXISTS (SELECT 1 FROM sys.sql_logins WHERE name = N'lab5_user')
  CREATE LOGIN lab5_user WITH PASSWORD = '$(LAB_PWD)';
GO
USE LAB5_HamBam;
GO
IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name = N'lab5_user')
  CREATE USER lab5_user FOR LOGIN lab5_user;
GO
GRANT SELECT, INSERT ON OBJECT::dbo.HashHistory TO lab5_user;
GRANT SELECT, INSERT ON OBJECT::dbo.PasswordUsers TO lab5_user;
GRANT SELECT, INSERT ON OBJECT::dbo.CertificateHistory TO lab5_user;
GO
