package XuatSac.presentation;

import XuatSac.business.service.DoctorServiceImpl;
import XuatSac.business.service.IDoctorService;
import XuatSac.model.Doctor;
import XuatSac.util.DBConnection;
import XuatSac.util.InputMethod;

import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;

public class DoctorApplication {
    private static final IDoctorService doctorService = new DoctorServiceImpl();

    public static void main(String[] args) {
        DBConnection.initDatabase();
        while(true){
            System.out.println("""
                    "================= QUẢN LÝ BÁC SĨ ================="
                    1. Xem danh sách bác sĩ.
                    2. Thêm bác sĩ mới
                    3. Thống kê chuyên khoa
                    4. Thoát
                    """);
            System.out.print("Lựa chọn của bạn: ");
            int choice = InputMethod.getInteger();
            switch (choice){
                case 1:
                    displayAllDoctor();
                    break;
                case 2:
                    addNewDoctor();
                    break;
                case 3:
                    statistical();
                    break;
                case 4:
                    System.exit(0);
                    break;
            }
        }
    }

    private static void displayAllDoctor(){
        List<Doctor> doctorList = doctorService.getAllDoctor();
        if(doctorList.isEmpty()){
            System.out.println("Danh sách trống");
            return;
        }

        for(Doctor doctor: doctorList){
            System.out.printf("ID: %s - Name: %s - Specialist: %s\n", doctor.getDoctorId(), doctor.getDoctorName(), doctor.getDoctorSpecialist());
        }
    }

    private static void addNewDoctor(){
        Doctor newDoctor = new Doctor();
        newDoctor.inputData(doctorService.getAllDoctor());
        boolean isSuccess = doctorService.addNewDoctor(newDoctor);
        if(isSuccess){
            System.out.println("Thêm bác sĩ thành công");
        }else {
            System.out.println("Thêm bác sĩ thất bại");
        }
    }

    private static void statistical(){
        doctorService.statistical();
    }
}
