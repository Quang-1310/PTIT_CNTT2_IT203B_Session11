package Kha.Kha2;

import java.sql.*;

public class DBPharmacy {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/Pharmacy_DB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Quang13102006";

    public static Connection openConnection() throws SQLException{
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        try(Connection conn = openConnection();
            Statement stmt = conn.createStatement())
        {
            String ddl = """
                    create table if not exists Pharmacy(
                        medicine_id int auto_increment primary key,
                        medicine_name varchar(255) not null,
                        stock int check(stock > 0)
                    )
                    """;

            int excuteResult = stmt.executeUpdate(ddl);
            if(excuteResult == 0){
                System.out.println("Tạo bản thành công");
            }

            String sql = """
                    select medicine_name, stock from pharmacy
                    """;

            ResultSet rs = stmt.executeQuery(sql);
            if(rs != null){
                while(rs.next()){
                    System.out.println("Thuốc " + rs.getString("medicine_name") + " Stock: " + rs.getString("stock"));
                }
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}

/*
Lệnh if không đủ để xử lý yêu cầu "in danh sách": bởi vì lệnh if chỉ chạy 1 lần trong khi in danh sách
ta cần phải duyệt toàn bộ

Con trỏ của ResultSet sẽ thay đổi như thế nào sau mỗi lần gọi next(): Con trỏ ResultSet sẽ di chuyển lần lượt
tới các bản ghi được trả về
 */
