package dao.impl;

import dao.AppointmentDAO;
import model.Appointment;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AppointmentDAOImpl implements AppointmentDAO {

    public void bookAppointment(Appointment a) {
        String sql = "INSERT INTO appointments(patient_id,doctor_id,date) VALUES (?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setString(3, a.getDate());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
