package service;

import dao.PatientDAO;
import dao.impl.PatientDAOImpl;
import model.Patient;

import java.util.List;

public class PatientService {
    private PatientDAO dao = new PatientDAOImpl();

    public void addPatient(Patient p) {
        dao.addPatient(p);
    }

    public List<Patient> getPatients() {
        return dao.getAllPatients();
    }
}
