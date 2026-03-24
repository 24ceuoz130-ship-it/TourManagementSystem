package com.tour.dao;

import com.tour.model.Booking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Booking Data Access Object (DAO)
 * Handles all database operations for Bookings table
 */
public class BookingDAO {

    /**
     * Add new booking to database
     * @param booking Booking object to insert
     * @return true if successful, false otherwise
     */
    public boolean addBooking(Booking booking) {
        String sql = "INSERT INTO bookings (user_id, tour_id, booking_date, status) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, booking.getUserId());
            stmt.setInt(2, booking.getTourId());
            
            // Convert String date to Timestamp for PostgreSQL
            java.sql.Timestamp timestamp = java.sql.Timestamp.valueOf(booking.getBookingDate() + " 00:00:00");
            stmt.setTimestamp(3, timestamp);
            
            stmt.setString(4, booking.getStatus());
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("✅ Booking inserted successfully. Rows affected: " + rowsAffected);
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error adding booking: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get booking by ID
     * @param id Booking ID
     * @return Booking object if found, null otherwise
     */
    public Booking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setTourId(rs.getInt("tour_id"));
                booking.setBookingDate(rs.getTimestamp("booking_date").toString());
                booking.setStatus(rs.getString("status"));
                return booking;
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting booking: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Get all bookings
     * @return List of all bookings
     */
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings ORDER BY id";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setTourId(rs.getInt("tour_id"));
                booking.setBookingDate(rs.getTimestamp("booking_date").toString());
                booking.setStatus(rs.getString("status"));
                bookings.add(booking);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all bookings: " + e.getMessage());
            e.printStackTrace();
        }
        return bookings;
    }

    /**
     * Get bookings by user ID
     * @param userId User ID
     * @return List of bookings for the user
     */
    public List<Booking> getBookingsByUserId(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ? ORDER BY booking_date DESC";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setTourId(rs.getInt("tour_id"));
                booking.setBookingDate(rs.getTimestamp("booking_date").toString());
                booking.setStatus(rs.getString("status"));
                bookings.add(booking);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting bookings by user ID: " + e.getMessage());
            e.printStackTrace();
        }
        return bookings;
    }

    /**
     * Update booking status
     * @param bookingId Booking ID
     * @param status New status
     * @return true if successful, false otherwise
     */
    public boolean updateBookingStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            stmt.setInt(2, bookingId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating booking status: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Delete booking by ID
     * @param id Booking ID to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteBooking(int id) {
        String sql = "DELETE FROM bookings WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting booking: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get total number of bookings
     * @return Total booking count
     */
    public int getBookingCount() {
        String sql = "SELECT COUNT(*) FROM bookings";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting booking count: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }
}