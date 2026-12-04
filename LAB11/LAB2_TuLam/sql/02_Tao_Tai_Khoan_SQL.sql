-- Chi dung cho SQL Server tren may thuc hanh.
-- Mat khau do de cap (xem tai lieu huong dan); KHONG ghi vao tep nop.
-- Chay: sqlcmd -v LAB_PWD="<mat khau>" -i 02_Tao_Tai_Khoan_SQL.sql
USE master;
GO
IF SUSER_ID(N'lab2_user') IS NULL
    CREATE LOGIN lab2_user WITH PASSWORD = '$(LAB_PWD)', CHECK_POLICY = ON;
GO
USE LAB2_MaHoaHienDai;
GO
IF DATABASE_PRINCIPAL_ID(N'lab2_user') IS NULL
    CREATE USER lab2_user FOR LOGIN lab2_user;
GO
IF IS_ROLEMEMBER(N'db_datareader', N'lab2_user') = 0
    ALTER ROLE db_datareader ADD MEMBER lab2_user;
IF IS_ROLEMEMBER(N'db_datawriter', N'lab2_user') = 0
    ALTER ROLE db_datawriter ADD MEMBER lab2_user;
GO
