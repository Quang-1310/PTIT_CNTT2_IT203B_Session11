package XuatSac.business.service;

import XuatSac.model.Doctor;

import java.util.List;

public interface IDoctorService {
    List<Doctor> getAllDoctor();
    boolean addNewDoctor(Doctor d);
    void statistical();
}
