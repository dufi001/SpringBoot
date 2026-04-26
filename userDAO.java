package com.airtel.IMS.dao;

import java.sql.*;

public class userDAO {

    private Connection con = DBConnection.getConnection();

    public boolean login(String username, String password) {

        try {
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if user exists

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean validateUser(String username, String password) {
        return login(username, password); // reuse same logic
    }
}