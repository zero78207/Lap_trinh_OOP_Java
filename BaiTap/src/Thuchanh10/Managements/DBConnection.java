package Thuchanh10.Managements;

import java.sql.*;

public class DBConnection {
    private static String url = "jdbc:sqlserver://localhost:1433;"
    	                                + "databaseName=QuanLyUngVien;"
    	                                + "encrypt=true;"
    	                                + "trustServerCertificate=true;";
    private static String user = "sa";
    private static String password = "MatKhauMoi@123";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url, user, password);
    }
}
