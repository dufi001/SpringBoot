package com.airtel.IMS.ui;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Dashboard");
        setSize(400,300);
        setLayout(new GridLayout(3,1,10,10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton add = new JButton("Add Device");
        JButton view = new JButton("Manage Devices");
        JButton assign = new JButton("Assign Device");

        add(add);
        add(view);
        add(assign);

        add.addActionListener(e -> new DeviceForm());
        view.addActionListener(e -> new DeviceListForm());
        assign.addActionListener(e -> new AssignDeviceForm());
     

        setVisible(true);
    }
}