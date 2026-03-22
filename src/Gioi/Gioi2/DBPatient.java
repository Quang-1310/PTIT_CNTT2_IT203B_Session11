package Gioi.Gioi2;

import java.sql.*;

public class DBPatient {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/Patient_DB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Quang13102006";

    public static Connection opentConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static String cleanInput(String input) {
        if (input == null) return "";

        String inputResult = input.replace("'", "''")
                .replace("--", "")
                .replace(";", "");

        return inputResult;
    }

    public static void main(String[] args) {
        String patientName = "' OR '1'='1";
        String safeName = cleanInput(patientName);

        try(Connection conn = opentConnection();
            Statement stmt = conn.createStatement())
        {
            String ddl = """
                    create table if not exists Patients(
                        patient_id int auto_increment primary key,
                        patient_name varchar(50) not null
                    )
                    """;

            stmt.executeUpdate(ddl);

            String sql = """
                    "SELECT * FROM Patients WHERE full_name = '" + safeName + "'";
                    """;

            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("Id " + rs.getInt("patient_id") + " Name: " + rs.getString("patient_name"));
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}

/*
Vế 1: full_name = '' (Có thể đúng hoặc sai tùy vào dữ liệu).
Vế 2: '1'='1' (Đây là một hằng số logic luôn luôn đúng).
Sử dụng OR thì chỉ cần 1 trong 2 vế trả về true thì sẽ trở thành đúng.
 */