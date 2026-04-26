package com.airtel.IMS.ui;

import com.airtel.IMS.dao.userDAO;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    public LoginForm() {

        setTitle("Login");
        setSize(300,200);
        setLayout(new GridLayout(3,2));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username"));
        add(username);

        add(new JLabel("Password"));
        add(password);

        add(new JLabel());
        add(loginBtn);

        loginBtn.addActionListener(e -> {

            String user = username.getText();
            String pass = new String(password.getPassword());

            userDAO dao = new userDAO();

            boolean ok = dao.validateUser(user, pass);

            System.out.println("LOGIN RESULT = " + ok); // 🔥 DEBUG LINE

            if (ok) {
                JOptionPane.showMessageDialog(this, "Login successful");

                this.dispose(); // close login

                new Dashboard().setVisible(true); // OPEN DASHBOARD

            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid credentials!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }
}