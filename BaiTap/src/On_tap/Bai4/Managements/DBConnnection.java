package On_tap.Bai4.Managements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnnection {
    private static String url = "jdbc:sqlserver://localhost:1433;"+
                                "databaseName = QLSanPham;"+
                                "encrypt=true;"+
                                "trustServerCertificate=true;";
    private static String user = "sa";
    private static String password = "MatKhauMoi@123";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url, user, password);
    }
}
