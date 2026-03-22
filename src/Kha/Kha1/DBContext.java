package Kha.Kha1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/Hospital_DB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Quang13102006";

    public static Connection openConnection() throws SQLException{
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Connection conn = null;
        try{
            conn = openConnection();
            if(conn != null){
                System.out.println("Kết nối thành công đến Hospital_DB");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            try {
                conn.close();
                System.out.println("Đã đóng kết nối đến Hospital_DB");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }
    }

}
