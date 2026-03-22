package XuatSac.business.dao;

import XuatSac.model.Doctor;
import XuatSac.util.DBConnection;

import javax.print.Doc;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDaoImpl implements IDoctorDao{
    private Doctor mapToDoctor(ResultSet resultSet) throws SQLException {
        return new Doctor(
                resultSet.getString("doctor_id"),
                resultSet.getString("doctor_name"),
                resultSet.getString("doctor_specialist")
        );
    }
    @Override
    public List<Doctor> findAll() {
        List<Doctor> doctorList = new ArrayList<>();

        try(Connection conn = DBConnection.openConnection();
            Statement stmt = conn.createStatement())
        {
            String sql = """
                select * from doctors
                """;

            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                Doctor newDoctor = mapToDoctor(rs);
                doctorList.add(newDoctor);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return doctorList;
    }

    @Override
    public boolean insert(Doctor doctor) {
        // Dùng dấu ? để đại diện cho tham số, cực kỳ an toàn
        String sql = "INSERT INTO Doctors (doctor_id, doctor_name, doctor_specialist) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getDoctorId());
            pstmt.setString(2, doctor.getDoctorName());
            pstmt.setString(3, doctor.getDoctorSpecialist());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void statistical() {
        String sql = "SELECT doctor_specialist, COUNT(*) as total FROM doctors GROUP BY doctor_specialist";

        try (Connection conn = DBConnection.openConnection();
             Statement stmt = conn.createStatement())
        {
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("----- THỐNG KÊ THEO CHUYÊN KHOA -----");
            while (rs.next()) {
                String specialist = rs.getString("doctor_specialist");
                int count = rs.getInt("total");
                System.out.printf("Chuyên khoa: %s | Số lượng: %d\n", specialist, count);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
