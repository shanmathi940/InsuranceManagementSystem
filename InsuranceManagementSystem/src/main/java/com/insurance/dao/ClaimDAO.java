package com.insurance.dao;

import com.insurance.util.DBConnection;
import java.sql.*;

public class ClaimDAO {

    public void addClaim(int custId, int policyId, double amount) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO claims(customer_id,policy_id,claim_amount,status) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, custId);
            ps.setInt(2, policyId);
            ps.setDouble(3, amount);
            ps.setString(4, "Pending");
            ps.executeUpdate();
            System.out.println("Claim Submitted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewClaims() {
        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM claims");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " Amount: " + rs.getDouble(4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}