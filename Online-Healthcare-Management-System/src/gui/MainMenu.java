package gui;

import javax.swing.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        JButton addPatientBtn = new JButton("Add Patient");
        JButton viewPatientBtn = new JButton("View Patients");
        JButton bookAppointmentBtn = new JButton("Book Appointment");

        addPatientBtn.addActionListener(e -> new PatientForm());
        viewPatientBtn.addActionListener(e -> new ViewPatientsPage());
        bookAppointmentBtn.addActionListener(e -> new BookAppointmentForm());

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(addPatientBtn);
        add(viewPatientBtn);
        add(bookAppointmentBtn);

        setTitle("Online Healthcare Management System");
        setSize(300, 200);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}
