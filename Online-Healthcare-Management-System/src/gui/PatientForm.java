package gui;

import model.Patient;
import service.PatientService;

import javax.swing.*;

public class PatientForm extends JFrame {

    public PatientForm() {
        JTextField name = new JTextField(10);
        JTextField age = new JTextField(10);
        JTextField gender = new JTextField(10);
        JTextField phone = new JTextField(10);

        JButton save = new JButton("Save");

        save.addActionListener(e -> {
            Patient p = new Patient(
                    0,
                    name.getText(),
                    Integer.parseInt(age.getText()),
                    gender.getText(),
                    phone.getText()
            );
            new PatientService().addPatient(p);
            JOptionPane.showMessageDialog(this, "Patient Added");
        });

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(new JLabel("Name")); add(name);
        add(new JLabel("Age")); add(age);
        add(new JLabel("Gender")); add(gender);
        add(new JLabel("Phone")); add(phone);
        add(save);

        setTitle("Add Patient");
        setSize(300, 300);
        setVisible(true);
    }
}
