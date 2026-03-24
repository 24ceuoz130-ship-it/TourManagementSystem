package com.tour.dao;

import com.tour.model.Tour;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Tour Data Access Object (DAO)
 * Handles all database operations for Tours table
 */
public class TourDAO {

    /**
     * Add new tour to database
     * @param tour Tour object to insert
     * @return true if successful, false otherwise
     */
    public boolean addTour(Tour tour) {
        String sql = "INSERT INTO tours (title, description, price, location, start_date, end_date) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tour.getTitle());
            stmt.setString(2, tour.getDescription());
            stmt.setBigDecimal(3, tour.getPrice());
            stmt.setString(4, tour.getLocation());
            stmt.setDate(5, Date.valueOf(tour.getStartDate()));
            stmt.setDate(6, Date.valueOf(tour.getEndDate()));
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding tour: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get tour by ID
     * @param id Tour ID
     * @return Tour object if found, null otherwise
     */
    public Tour getTourById(int id) {
        String sql = "SELECT * FROM tours WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Tour tour = new Tour();
                tour.setId(rs.getInt("id"));
                tour.setTitle(rs.getString("title"));
                tour.setDescription(rs.getString("description"));
                tour.setPrice(rs.getBigDecimal("price"));
                tour.setLocation(rs.getString("location"));
                
                Date startDate = rs.getDate("start_date");
                Date endDate = rs.getDate("end_date");
                
                if (startDate != null) {
                    tour.setStartDate(startDate.toLocalDate());
                }
                if (endDate != null) {
                    tour.setEndDate(endDate.toLocalDate());
                }
                
                return tour;
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting tour: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Get all tours
     * @return List of all tours
     */
    public List<Tour> getAllTours() {
        List<Tour> tours = new ArrayList<>();
        String sql = "SELECT * FROM tours ORDER BY start_date DESC";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Tour tour = new Tour();
                tour.setId(rs.getInt("id"));
                tour.setTitle(rs.getString("title"));
                tour.setDescription(rs.getString("description"));
                tour.setPrice(rs.getBigDecimal("price"));
                tour.setLocation(rs.getString("location"));
                
                Date startDate = rs.getDate("start_date");
                Date endDate = rs.getDate("end_date");
                
                if (startDate != null) {
                    tour.setStartDate(startDate.toLocalDate());
                }
                if (endDate != null) {
                    tour.setEndDate(endDate.toLocalDate());
                }
                
                tours.add(tour);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all tours: " + e.getMessage());
            e.printStackTrace();
        }
        return tours;
    }

    /**
     * Get tours by location
     * @param location Location to search
     * @return List of tours in that location
     */
    public List<Tour> getToursByLocation(String location) {
        List<Tour> tours = new ArrayList<>();
        String sql = "SELECT * FROM tours WHERE location ILIKE ? ORDER BY start_date";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + location + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Tour tour = new Tour();
                tour.setId(rs.getInt("id"));
                tour.setTitle(rs.getString("title"));
                tour.setDescription(rs.getString("description"));
                tour.setPrice(rs.getBigDecimal("price"));
                tour.setLocation(rs.getString("location"));
                
                Date startDate = rs.getDate("start_date");
                Date endDate = rs.getDate("end_date");
                
                if (startDate != null) {
                    tour.setStartDate(startDate.toLocalDate());
                }
                if (endDate != null) {
                    tour.setEndDate(endDate.toLocalDate());
                }
                
                tours.add(tour);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting tours by location: " + e.getMessage());
            e.printStackTrace();
        }
        return tours;
    }

    /**
     * Update tour information
     * @param tour Tour object with updated data
     * @return true if successful, false otherwise
     */
    public boolean updateTour(Tour tour) {
        String sql = "UPDATE tours SET title = ?, description = ?, price = ?, location = ?, start_date = ?, end_date = ? WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tour.getTitle());
            stmt.setString(2, tour.getDescription());
            stmt.setBigDecimal(3, tour.getPrice());
            stmt.setString(4, tour.getLocation());
            stmt.setDate(5, Date.valueOf(tour.getStartDate()));
            stmt.setDate(6, Date.valueOf(tour.getEndDate()));
            stmt.setInt(7, tour.getId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating tour: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Delete tour by ID
     * @param id Tour ID to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteTour(int id) {
        String sql = "DELETE FROM tours WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting tour: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get total number of tours
     * @return Total tour count
     */
    public int getTourCount() {
        String sql = "SELECT COUNT(*) FROM tours";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting tour count: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Get upcoming tours
     * @return List of tours starting in future
     */
    public List<Tour> getUpcomingTours() {
        List<Tour> tours = new ArrayList<>();
        String sql = "SELECT * FROM tours WHERE start_date > CURRENT_DATE ORDER BY start_date";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Tour tour = new Tour();
                tour.setId(rs.getInt("id"));
                tour.setTitle(rs.getString("title"));
                tour.setDescription(rs.getString("description"));
                tour.setPrice(rs.getBigDecimal("price"));
                tour.setLocation(rs.getString("location"));
                
                Date startDate = rs.getDate("start_date");
                Date endDate = rs.getDate("end_date");
                
                if (startDate != null) {
                    tour.setStartDate(startDate.toLocalDate());
                }
                if (endDate != null) {
                    tour.setEndDate(endDate.toLocalDate());
                }
                
                tours.add(tour);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting upcoming tours: " + e.getMessage());
            e.printStackTrace();
        }
        return tours;
    }
}