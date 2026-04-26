package com.airtel.IMS.ui;

import com.airtel.IMS.controller.DeviceController;

import javax.swing.*;
import java.awt.*;

public class DeviceForm extends JFrame {

    public DeviceForm() {

        setTitle("Add Device");
        setSize(400, 250);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        JTextField name = new JTextField();
        JTextField type = new JTextField();
        JTextField serial = new JTextField();

        JButton save = new JButton("Save");

        add(new JLabel("Name")); add(name);
        add(new JLabel("Type")); add(type);
        add(new JLabel("Serial")); add(serial);
        add(new JLabel()); add(save);

        // ✅ USE CONTROLLER (NOT DAO)
        DeviceController controller = new DeviceController();

        save.addActionListener(e -> {

            controller.addDevice(
                name.getText(),
                type.getText(),
                serial.getText()
            );

            JOptionPane.showMessageDialog(this,
                "Device saved successfully!");

            dispose();
        });

        setVisible(true);
    }
}