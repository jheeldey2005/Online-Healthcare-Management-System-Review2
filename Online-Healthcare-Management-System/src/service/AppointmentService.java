package service;

import dao.AppointmentDAO;
import dao.impl.AppointmentDAOImpl;
import model.Appointment;

public class AppointmentService {
    private AppointmentDAO dao = new AppointmentDAOImpl();

    public void book(Appointment a) {
        dao.bookAppointment(a);
    }
}
