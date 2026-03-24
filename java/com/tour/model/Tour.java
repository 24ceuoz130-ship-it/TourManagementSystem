package com.tour.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Tour Model Class
 * Represents a tour package in the Tour Management System
 * 
 * Database columns: id, title, description, price, location, start_date, end_date
 */
public class Tour implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String title;            // Tour title/name
    private String description;      // Tour description
    private BigDecimal price;        // Tour price
    private String location;         // Destination location
    private LocalDate startDate;     // Tour start date
    private LocalDate endDate;       // Tour end date

    // ========== CONSTRUCTORS ==========
    
    /**
     * Default Constructor
     */
    public Tour() {
    }

    /**
     * Constructor for creating new tour
     */
    public Tour(String title, String description, BigDecimal price, String location, 
                LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.location = location;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    /**
     * Constructor with all fields
     */
    public Tour(int id, String title, String description, BigDecimal price, String location, 
                LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.location = location;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // ========== GETTERS & SETTERS ==========
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    // ========== UTILITY METHODS ==========
    
    /**
     * Calculate tour duration in days
     */
    public long getDurationInDays() {
        if (startDate != null && endDate != null) {
            return java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
        }
        return 0;
    }

    /**
     * Check if tour is upcoming
     */
    public boolean isUpcoming() {
        return startDate != null && startDate.isAfter(LocalDate.now());
    }

    /**
     * Check if tour is ongoing
     */
    public boolean isOngoing() {
        LocalDate today = LocalDate.now();
        return startDate != null && endDate != null && 
               !today.isBefore(startDate) && !today.isAfter(endDate);
    }

    /**
     * Check if tour is completed
     */
    public boolean isCompleted() {
        return endDate != null && endDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return "Tour{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", price=$" + price +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", duration=" + getDurationInDays() + " days" +
                '}';
    }
}