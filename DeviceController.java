package com.airtel.IMS.controller;

import com.airtel.IMS.dao.DeviceDAO;
import com.airtel.IMS.model.Device;

import java.util.List;

public class DeviceController {

    private DeviceDAO deviceDAO = new DeviceDAO();

    // CREATE DEVICE
    public void addDevice(String name, String type, String serial) {

        Device d = new Device();
        d.setName(name);
        d.setType(type);
        d.setSerial(serial);

        deviceDAO.save(d);
    }

    // UPDATE DEVICE
    public void updateDevice(int id, String name, String type, String serial) {

        Device d = new Device();
        d.setId(id);
        d.setName(name);
        d.setType(type);
        d.setSerial(serial);

        deviceDAO.update(d);
    }

    // DELETE DEVICE
    public void deleteDevice(int id) {
        deviceDAO.delete(id);
    }

    // GET ALL DEVICES
    public List<Device> getAllDevices() {
        return deviceDAO.findAll();
    }

    // GET ONE DEVICE
    public Device getDeviceById(int id) {
        return deviceDAO.findById(id);
    }

    // ASSIGN DEVICE
    public void assignDevice(int deviceId, String employee, String department) {
        deviceDAO.assignDevice(deviceId, employee, department);
    }

    // COUNT DEVICES
    public int countDevices() {
        return deviceDAO.countDevices();
    }
}