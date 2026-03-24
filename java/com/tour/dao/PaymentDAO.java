package com.tour.dao;

import com.tour.model.Payment;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Payment Data Access Object (DAO)
 * Handles all database operations for Payments table
 */
public class PaymentDAO {

    /**
     * Add new payment to database
     * @param payment Payment object to insert
     * @return true if successful, false otherwise
     */
    public boolean addPayment(Payment payment) {
        String sql = "INSERT INTO payments (booking_id, amount, method, status) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, payment.getBookingId());
            stmt.setBigDecimal(2, payment.getAmount());
            stmt.setString(3, payment.getMethod());
            stmt.setString(4, payment.getStatus());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding payment: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get payment by ID
     * @param id Payment ID
     * @return Payment object if found, null otherwise
     */
    public Payment getPaymentById(int id) {
        String sql = "SELECT * FROM payments WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Payment payment = new Payment();
                payment.setId(rs.getInt("id"));
                payment.setBookingId(rs.getInt("booking_id"));
                payment.setAmount(rs.getBigDecimal("amount"));
                payment.setMethod(rs.getString("method"));
                payment.setStatus(rs.getString("status"));
                
                Timestamp paymentDate = rs.getTimestamp("payment_date");
                if (paymentDate != null) {
                    payment.setPaymentDate(paymentDate.toLocalDateTime());
                }
                
                return payment;
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting payment: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Get all payments
     * @return List of all payments
     */
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments ORDER BY payment_date DESC";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Payment payment = new Payment();
                payment.setId(rs.getInt("id"));
                payment.setBookingId(rs.getInt("booking_id"));
                payment.setAmount(rs.getBigDecimal("amount"));
                payment.setMethod(rs.getString("method"));
                payment.setStatus(rs.getString("status"));
                
                Timestamp paymentDate = rs.getTimestamp("payment_date");
                if (paymentDate != null) {
                    payment.setPaymentDate(paymentDate.toLocalDateTime());
                }
                
                payments.add(payment);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all payments: " + e.getMessage());
            e.printStackTrace();
        }
        return payments;
    }

    /**
     * Get payments by booking ID
     * @param bookingId Booking ID to search
     * @return List of payments for that booking
     */
    public List<Payment> getPaymentsByBookingId(int bookingId) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE booking_id = ? ORDER BY payment_date DESC";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, bookingId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Payment payment = new Payment();
                payment.setId(rs.getInt("id"));
                payment.setBookingId(rs.getInt("booking_id"));
                payment.setAmount(rs.getBigDecimal("amount"));
                payment.setMethod(rs.getString("method"));
                payment.setStatus(rs.getString("status"));
                
                Timestamp paymentDate = rs.getTimestamp("payment_date");
                if (paymentDate != null) {
                    payment.setPaymentDate(paymentDate.toLocalDateTime());
                }
                
                payments.add(payment);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting payments by booking: " + e.getMessage());
            e.printStackTrace();
        }
        return payments;
    }

    /**
     * Update payment status
     * @param paymentId Payment ID to update
     * @param status New status
     * @return true if successful, false otherwise
     */
    public boolean updatePaymentStatus(int paymentId, String status) {
        String sql = "UPDATE payments SET status = ? WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            stmt.setInt(2, paymentId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating payment status: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Delete payment by ID
     * @param id Payment ID to delete
     * @return true if successful, false otherwise
     */
    public boolean deletePayment(int id) {
        String sql = "DELETE FROM payments WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting payment: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get total amount of all completed payments
     * @return Total amount
     */
    public BigDecimal getTotalCompletedPayments() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'completed'";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting total payments: " + e.getMessage());
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }

    /**
     * Get total number of payments
     * @return Total payment count
     */
    public int getPaymentCount() {
        String sql = "SELECT COUNT(*) FROM payments";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting payment count: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Get payments by status
     * @param status Status to search (completed, pending, failed)
     * @return List of payments with that status
     */
    public List<Payment> getPaymentsByStatus(String status) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE status = ? ORDER BY payment_date DESC";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Payment payment = new Payment();
                payment.setId(rs.getInt("id"));
                payment.setBookingId(rs.getInt("booking_id"));
                payment.setAmount(rs.getBigDecimal("amount"));
                payment.setMethod(rs.getString("method"));
                payment.setStatus(rs.getString("status"));
                
                Timestamp paymentDate = rs.getTimestamp("payment_date");
                if (paymentDate != null) {
                    payment.setPaymentDate(paymentDate.toLocalDateTime());
                }
                
                payments.add(payment);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting payments by status: " + e.getMessage());
            e.printStackTrace();
        }
        return payments;
    }
}