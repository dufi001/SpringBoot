package com.airtel.IMS.ui;

import com.airtel.IMS.controller.DeviceController;

import javax.swing.*;
import java.awt.*;

public class AssignDeviceForm extends JFrame {

    public AssignDeviceForm() {

        setTitle("Assign Device");
        setSize(350, 250);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        JTextField id = new JTextField();
        JTextField employee = new JTextField();
        JTextField dept = new JTextField();

        JButton assign = new JButton("Assign");

        add(new JLabel("Device ID")); add(id);
        add(new JLabel("Employee")); add(employee);
        add(new JLabel("Department")); add(dept);
        add(new JLabel()); add(assign);

        DeviceController controller = new DeviceController();

        assign.addActionListener(e -> {
            try {
                int deviceId = Integer.parseInt(id.getText().trim());

                controller.assignDevice(
                    deviceId,
                    employee.getText(),
                    dept.getText()
                );

                JOptionPane.showMessageDialog(this,
                        "Device assigned successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Device ID must be a number!");

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}