package XuatSac.business.dao;

import XuatSac.model.Doctor;

import java.util.List;

public interface IDoctorDao {
    List<Doctor> findAll();
    boolean insert(Doctor doctor);
    void statistical();
}
