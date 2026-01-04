package gui;

import model.Appointment;
import service.AppointmentService;

import javax.swing.*;

public class BookAppointmentForm extends JFrame {

    public BookAppointmentForm() {
        JTextField patientId = new JTextField(10);
        JTextField doctorId = new JTextField(10);
        JTextField date = new JTextField(10);

        JButton book = new JButton("Book");

        book.addActionListener(e -> {
            Appointment a = new Appointment(
                    0,
                    Integer.parseInt(patientId.getText()),
                    Integer.parseInt(doctorId.getText()),
                    date.getText()
            );
            new AppointmentService().book(a);
            JOptionPane.showMessageDialog(this, "Appointment Booked");
        });

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(new JLabel("Patient ID")); add(patientId);
        add(new JLabel("Doctor ID")); add(doctorId);
        add(new JLabel("Date")); add(date);
        add(book);

        setTitle("Book Appointment");
        setSize(300, 250);
        setVisible(true);
    }
}
