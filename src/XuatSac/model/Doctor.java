package XuatSac.model;

import XuatSac.util.InputMethod;

import javax.print.Doc;
import java.util.List;

public class Doctor {
    private String doctorId;
    private String doctorName;
    private String doctorSpecialist;

    public Doctor() {
    }

    public Doctor(String doctorId, String doctorName, String doctorSpecialist) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.doctorSpecialist = doctorSpecialist;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorSpecialist() {
        return doctorSpecialist;
    }

    public void setDoctorSpecialist(String doctorSpecialist) {
        this.doctorSpecialist = doctorSpecialist;
    }

     public void inputData(List<Doctor> doctorList){
        while(true){
            System.out.print("Nhập mã bác sĩ: ");
            String doctorId = InputMethod.getString();
            if(doctorId.isEmpty()){
                System.out.println("Mã bác sĩ không được để trống");
                continue;
            }

            boolean isExists = doctorList.stream().anyMatch(doctor -> doctor.getDoctorId().equals(doctorId));
            if(isExists){
                System.out.println("Mã bác sĩ đã tồn tại. Vui lòng nhập lại");
                continue;
            }
            else {
                this.doctorId = doctorId;
                break;
            }
        }

        while(true){
            System.out.print("Nhập tên bác sĩ: ");
            String doctorName = InputMethod.getString();
            if(doctorName.isEmpty()){
                System.out.println("Tên bác sĩ không được để trống");
                continue;
            }

            this.doctorName = doctorName;
            break;
        }

        while(true){
            System.out.print("Nhâp chuyên khoa bác sĩ: ");
            String doctorSpecialist = InputMethod.getString();
            if(doctorSpecialist.isEmpty()){
                System.out.println("Chuyên khoa bác sĩ không được để trống");
                continue;
            }

            this.doctorSpecialist = doctorSpecialist;
            break;
        }
     }


}
