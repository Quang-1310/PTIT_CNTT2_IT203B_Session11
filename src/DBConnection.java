import java.sql.*;

public class DBConnection {
    // Cấu hình kết nối database
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/ss11?createDatabaseIfNotExist=true";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Quang13102006";

    public static Connection openConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) {
        try (Connection conn = openConnection();
             Statement stmt = conn.createStatement())
        {
            // 1. Tạo bảng (nếu chưa có)
            String ddl = """
                    CREATE TABLE IF NOT EXISTS Student(
                        id int auto_increment primary key,
                        name varchar(255) not null,
                        gpa decimal(10, 2) check(gpa > 0)
                    )
                    """;
            String sql = "SELECT id, name, gpa FROM Student";
            if(stmt.execute(sql)) {
                System.out.println("Kết nối thành công: Hoàng Minh Quang\n");
            }

            // Dùng executeQuery để lấy thẳng ResultSet
//            try (ResultSet rs = stmt.executeQuery(sql)) {
//                System.out.println("--- Danh sách sinh viên ---");
//                boolean hasData = false;
//                while (rs.next()) {
//                    hasData = true;
//                    System.out.println("ID: " + rs.getInt("id") +
//                            " | Name: " + rs.getString("name") +
//                            " | GPA: " + rs.getDouble("gpa"));
//                }
//
//                if (!hasData) {
//                    System.out.println("Chưa có dữ liệu sinh viên nào trong bảng.");
//                }
//            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}