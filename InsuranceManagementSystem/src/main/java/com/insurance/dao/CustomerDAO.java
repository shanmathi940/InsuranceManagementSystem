package com.insurance.dao;

import com.insurance.util.DBConnection;
import java.sql.*;

public class CustomerDAO {

    public void addCustomer(String name, String email, String phone) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO customers(name,email,phone) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.executeUpdate();
            System.out.println("Customer Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCustomers() {
        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM customers");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}