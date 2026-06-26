import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentForm implements ActionListener {

    JTextField txtName, txtId, txtCourse, txtEmail;
    JButton btnRegister, btnClear;

    StudentForm() {

        JFrame frm = new JFrame("Student Registration Form");

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));

        formPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Course:"));
        txtCourse = new JTextField();
        formPanel.add(txtCourse);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        JPanel buttonPanel = new JPanel();

        btnRegister = new JButton("Register");
        btnClear = new JButton("Clear");

        btnRegister.addActionListener(this);
        btnClear.addActionListener(this);

        buttonPanel.add(btnRegister);
        buttonPanel.add(btnClear);

        frm.add(formPanel, BorderLayout.CENTER);
        frm.add(buttonPanel, BorderLayout.SOUTH);

        frm.setSize(400, 250);
        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == btnRegister) {

            String name = txtName.getText();
            String id = txtId.getText();
            String course = txtCourse.getText();
            String email = txtEmail.getText();

            new StudentDetails(name, id, course, email);

        } else {

            txtName.setText("");
            txtId.setText("");
            txtCourse.setText("");
            txtEmail.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}