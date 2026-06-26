import javax.swing.*;
import java.awt.*;

public class StudentDetails extends JFrame {

    StudentDetails(String name, String id, String course, String email) {

        setTitle("Student Details");

        setLayout(new GridLayout(5, 1, 5, 5));

        add(new JLabel("Student Name : " + name));
        add(new JLabel("Student ID : " + id));
        add(new JLabel("Course : " + course));
        add(new JLabel("Email : " + email));

        JButton close = new JButton("Close");
        close.addActionListener(e -> dispose());

        add(close);

        setSize(350, 250);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}