package service;

import dao.DoctorDAO;
import dao.impl.DoctorDAOImpl;
import model.Doctor;

import java.util.List;

public class DoctorService {
    private DoctorDAO dao = new DoctorDAOImpl();

    public List<Doctor> getDoctors() {
        return dao.getAllDoctors();
    }
}
