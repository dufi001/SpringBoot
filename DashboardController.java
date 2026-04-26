package com.airtel.IMS.controller;

import com.airtel.IMS.dao.DeviceDAO;

public class DashboardController {

    private DeviceDAO deviceDAO = new DeviceDAO();

    public int getTotalDevices() {
        return deviceDAO.countDevices();
    }

    public int getActiveDevices() {
        return deviceDAO.countDevices();
    }
}