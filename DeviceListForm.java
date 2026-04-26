package com.airtel.IMS.ui;

import com.airtel.IMS.controller.DeviceController;
import com.airtel.IMS.model.Device;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DeviceListForm extends JFrame {

    JTable table;
    DefaultTableModel model;

    DeviceController controller = new DeviceController();

    public DeviceListForm() {

        setTitle("Devices");
        setSize(750, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Type");
        model.addColumn("Serial");
        model.addColumn("Status");
        model.addColumn("Assigned To");

        table = new JTable(model);

        loadData();

        JButton delete = new JButton("Delete");
        JButton refresh = new JButton("Refresh");
        JButton returnBtn = new JButton("Return");

        JPanel panel = new JPanel();
        panel.add(delete);
        panel.add(returnBtn);
        panel.add(refresh);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        delete.addActionListener(e -> deleteSelected());
        refresh.addActionListener(e -> reload());
        returnBtn.addActionListener(e -> returnSelected());

        setVisible(true);
    }

    private void loadData() {

        List<Device> list = controller.getAllDevices();

        for (Device d : list) {

            model.addRow(new Object[]{
                d.getId(),
                d.getName(),
                d.getType(),
                d.getSerial(),
                d.getStatus() != null ? d.getStatus() : "N/A",
                d.getAssignedTo() != null ? d.getAssignedTo() : "N/A"
            });
        }
    }

    private void reload() {
        model.setRowCount(0);
        loadData();
    }

    private void deleteSelected() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());

            controller.deleteDevice(id);
            reload();
        }
    }

    private void returnSelected() {
        System.out.println("Return button clicked");
    }
}