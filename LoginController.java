package com.airtel.IMS.controller;

import com.airtel.IMS.dao.userDAO;


public class LoginController {

    private userDAO userDAO = new userDAO();

    public boolean login(String username, String password) {
        return userDAO.validateUser(username, password);
    }
}
