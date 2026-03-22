package Gioi.Gioi1;

import java.sql.*;

public class DBBED {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/Bed_DB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Quang13102006";

    public static Connection openConnection() throws SQLException {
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
                    create table if not exists Beds(
                        bed_id int auto_increment primary key,
                        bed_status varchar(50)
                    )
                    """;

            stmt.executeUpdate(ddl);

            String sqlUpdate = """
                    update Beds set bed_status = "Occupied" where bed_id = 1
                    """;

            String sqlSelect = """
                    select * from beds
                    """;

            int lineAffectd = stmt.executeUpdate(sqlUpdate);
            ResultSet rs = stmt.executeQuery(sqlSelect);
            if(lineAffectd == 0){
                System.out.println("Không có giường nào được cập nhật. Id không tồn tại");
            }
            else{
                System.out.println("Cập nhật giường bệnh thành công");
                while(rs.next()){
                    System.out.println("ID " + rs.getInt("bed_id") + " Status: " + rs.getString("bed_status"));
                }

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}

/*
Giá trị trả về của executeUpdate() có ý nghĩa gì: executeUpdate() trả về int. > 0 trả về số dòng bị thay đổi. = 0 không có dòng nào bị thay đổi
Làm thế nào để dùng giá trị này nhằm phản hồi chính xác cho y tá rằng "Mã giường này không tồn tại": nếu giá trị trả về > 0 thì có sự thay đổi
còn = 0 tức là không tìm thấy giường có id cân thay đổi và thông báo ra ngoài

 */