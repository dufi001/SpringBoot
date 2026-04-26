package com.airtel.IMS.dao;

import com.airtel.IMS.model.Device;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeviceDAO {

    Connection con = DBConnection.getConnection();

    // CREATE
    public void save(Device d) {
        try {
            String sql = "INSERT INTO devices(name,type,serial,status,assigned_to,department,employee,created_at) "
                       + "VALUES(?,?,?,?,?,?,?,NOW())";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getName());
            ps.setString(2, d.getType());
            ps.setString(3, d.getSerial());
            ps.setString(4, d.getStatus());      
            ps.setString(5, d.getAssignedTo()); 
            ps.setString(6, d.getDepartment());   
            ps.setString(7, d.getEmployee());     

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ASSIGN DEVICE
    public void assignDevice(int deviceId, String employee, String department) {
        try {
            String sql = "UPDATE devices "
                       + "SET employee=?, department=?, assigned_to=?, status='ASSIGNED' "
                       + "WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, employee);
            ps.setString(2, department);
            ps.setString(3, employee);
            ps.setInt(4, deviceId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void update(Device d) {
        try {
            String sql = "UPDATE devices "
                       + "SET name=?, type=?, serial=?, status=?, assigned_to=?, department=?, employee=? "
                       + "WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getName());
            ps.setString(2, d.getType());
            ps.setString(3, d.getSerial());
            ps.setString(4, d.getStatus());
            ps.setString(5, d.getAssignedTo());
            ps.setString(6, d.getDepartment());
            ps.setString(7, d.getEmployee());
            ps.setInt(8, d.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        try {
            String sql = "DELETE FROM devices WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // FIND ALL
    public List<Device> findAll() {

        List<Device> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM devices";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Device d = new Device();

                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setType(rs.getString("type"));
                d.setSerial(rs.getString("serial"));
                d.setStatus(rs.getString("status"));
                d.setAssignedTo(rs.getString("assigned_to"));
                d.setDepartment(rs.getString("department"));
                d.setEmployee(rs.getString("employee"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // FIND BY ID
    public Device findById(int id) {

        try {
            String sql = "SELECT * FROM devices WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Device d = new Device();

                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setType(rs.getString("type"));
                d.setSerial(rs.getString("serial"));
                d.setStatus(rs.getString("status"));
                d.setAssignedTo(rs.getString("assigned_to"));
                d.setDepartment(rs.getString("department"));
                d.setEmployee(rs.getString("employee"));

                return d;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // COUNT ALL
    public int countDevices() {
        try {
            String sql = "SELECT COUNT(*) FROM devices";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // COUNT ACTIVE
    public int countActiveDevices() {
        try {
            String sql = "SELECT COUNT(*) FROM devices WHERE status='AVAILABLE'";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}