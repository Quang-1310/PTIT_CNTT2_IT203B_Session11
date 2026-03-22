package XuatSac.business.service;

import XuatSac.business.dao.DoctorDaoImpl;
import XuatSac.business.dao.IDoctorDao;
import XuatSac.model.Doctor;

import java.util.List;

public class DoctorServiceImpl implements IDoctorService{
    private final IDoctorDao doctorDao = new DoctorDaoImpl();
    @Override
    public List<Doctor> getAllDoctor() {
        return doctorDao.findAll();
    }

    @Override
    public boolean addNewDoctor(Doctor d) {
        return doctorDao.insert(d);
    }

    @Override
    public void statistical() {
        doctorDao.statistical();
    }
}
