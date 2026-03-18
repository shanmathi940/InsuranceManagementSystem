package com.insurance.dao;

import com.insurance.util.DBConnection;
import java.sql.*;

public class PolicyDAO {

    public void addPolicy(String name, double premium, int duration) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO policies(policy_name,premium,duration) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setDouble(2, premium);
            ps.setInt(3, duration);
            ps.executeUpdate();
            System.out.println("Policy Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewPolicies() {
        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM policies");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}