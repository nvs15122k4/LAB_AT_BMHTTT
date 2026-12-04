-- Mat khau KHONG ghi trong tep nop. Chay:
--   sqlcmd -v LAB_PWD="<mat khau>" -i 02_Tao_User_SQL.sql
USE master;
GO
IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name=N'lab4_user')
BEGIN
    CREATE LOGIN lab4_user WITH PASSWORD=N'$(LAB_PWD)', CHECK_POLICY=ON;
END;
GO
USE LAB4_DHSocket;
GO
IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name=N'lab4_user')
BEGIN
    CREATE USER lab4_user FOR LOGIN lab4_user;
END;
GO
GRANT SELECT, INSERT ON dbo.EventHistory TO lab4_user;
GO
