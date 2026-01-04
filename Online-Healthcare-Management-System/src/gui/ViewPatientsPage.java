package gui;

import model.Patient;
import service.PatientService;

import javax.swing.*;
import java.util.List;

public class ViewPatientsPage extends JFrame {

    public ViewPatientsPage() {
        JTextArea area = new JTextArea(15, 30);
        List<Patient> patients = new PatientService().getPatients();

        for (Patient p : patients) {
            area.append(
                p.getId() + " | " +
                p.getName() + " | " +
                p.getAge() + " | " +
                p.getGender() + " | " +
                p.getPhone() + "\n"
            );
        }

        add(new JScrollPane(area));
        setTitle("All Patients");
        setSize(400, 300);
        setVisible(true);
    }
}
