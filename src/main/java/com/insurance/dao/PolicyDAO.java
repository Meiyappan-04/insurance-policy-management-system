package com.insurance.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.insurance.model.Policy;
import com.insurance.util.DBConnection;

public class PolicyDAO {

    // 1. Add Policy
    public boolean addPolicy(Policy policy) {
        String sql = "INSERT INTO policies "
                + "(policy_name, policy_type, customer_name, "
                + "premium_amount, duration_years, start_date) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, policy.getPolicyName());
            ps.setString(2, policy.getPolicyType());
            ps.setString(3, policy.getCustomerName());
            ps.setDouble(4, policy.getPremiumAmount());
            ps.setInt(5, policy.getDurationYears());
            ps.setDate(6, policy.getStartDate());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. View All Policies
    public List<Policy> getAllPolicies() {
        List<Policy> policies = new ArrayList<>();
        String sql = "SELECT * FROM policies";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Policy policy = new Policy();
                policy.setPolicyId(rs.getInt("policy_id"));
                policy.setPolicyName(rs.getString("policy_name"));
                policy.setPolicyType(rs.getString("policy_type"));
                policy.setCustomerName(rs.getString("customer_name"));
                policy.setPremiumAmount(rs.getDouble("premium_amount"));
                policy.setDurationYears(rs.getInt("duration_years"));
                policy.setStartDate(rs.getDate("start_date"));
                policies.add(policy);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return policies;
    }

    // 3. Update Policy
    public boolean updatePolicy(Policy policy) {
        String sql = "UPDATE policies SET policy_name=?, "
                + "policy_type=?, customer_name=?, premium_amount=?, "
                + "duration_years=?, start_date=? WHERE policy_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, policy.getPolicyName());
            ps.setString(2, policy.getPolicyType());
            ps.setString(3, policy.getCustomerName());
            ps.setDouble(4, policy.getPremiumAmount());
            ps.setInt(5, policy.getDurationYears());
            ps.setDate(6, policy.getStartDate());
            ps.setInt(7, policy.getPolicyId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 4. Delete Policy
    public boolean deletePolicy(int policyId) {
        String sql = "DELETE FROM policies WHERE policy_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, policyId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public Policy getPolicyById(int policyId) {
        String sql = "SELECT * FROM policies WHERE policy_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, policyId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Policy policy = new Policy();

                policy.setPolicyId(rs.getInt("policy_id"));
                policy.setPolicyName(rs.getString("policy_name"));
                policy.setPolicyType(rs.getString("policy_type"));
                policy.setCustomerName(rs.getString("customer_name"));
                policy.setPremiumAmount(rs.getDouble("premium_amount"));
                policy.setDurationYears(rs.getInt("duration_years"));
                policy.setStartDate(rs.getDate("start_date"));

                return policy;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
