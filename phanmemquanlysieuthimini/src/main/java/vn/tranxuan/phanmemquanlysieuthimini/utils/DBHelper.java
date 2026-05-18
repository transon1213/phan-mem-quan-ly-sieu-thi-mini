package vn.tranxuan.phanmemquanlysieuthimini.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBHelper {

    private static final String URL =
    "jdbc:sqlserver://localhost:1433;databaseName=QLSieuThiMini;encrypt=false";

    private static final String USER = "sa";
    private static final String PASSWORD = "123456";



    public static Connection getConnection() throws Exception {
    Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
    return DriverManager.getConnection(URL, USER, PASSWORD);
}


    public static void main(String[] args) {
        try {
            System.out.println(getConnection());
            System.out.println("Kết nối DB OK");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
