-- BAI 3 - TAO SQL LOGIN CHI DUOC INSERT/SELECT LICH SU
-- Mat khau do de cap, KHONG ghi vao tep nop. Chay:
--   sqlcmd -v LAB_PWD="<mat khau>" -i 02_Tao_TaiKhoan_LAB.sql
-- SQL Server phai bat SQL Server and Windows Authentication mode (Mixed mode).
USE master;
GO
IF SUSER_ID(N'lab3_user') IS NULL
BEGIN
    CREATE LOGIN lab3_user WITH PASSWORD = '$(LAB_PWD)', CHECK_POLICY = ON;
END;
GO
USE LAB3_MaHoaKhoaCongKhai;
GO
IF DATABASE_PRINCIPAL_ID(N'lab3_user') IS NULL
BEGIN
    CREATE USER lab3_user FOR LOGIN lab3_user;
END;
GO
GRANT SELECT, INSERT ON OBJECT::dbo.History TO lab3_user;
GO
