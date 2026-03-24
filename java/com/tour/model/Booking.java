package com.tour.model;

/**
 * Booking Model Class
 */
public class Booking {
    private int id;
    private int userId;
    private int tourId;
    private String bookingDate;  // CHANGED TO STRING
    private String status;

    // Constructor 1: Empty
    public Booking() {
    }

    // Constructor 2: With parameters
    public Booking(int userId, int tourId, String status) {
        this.userId = userId;
        this.tourId = tourId;
        this.status = status;
        this.bookingDate = java.time.LocalDate.now().toString();
    }

    // Constructor 3: Full
    public Booking(int id, int userId, int tourId, String bookingDate, String status) {
        this.id = id;
        this.userId = userId;
        this.tourId = tourId;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getTourId() {
        return tourId;
    }

    public void setTourId(int tourId) {
        this.tourId = tourId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", userId=" + userId +
                ", tourId=" + tourId +
                ", bookingDate='" + bookingDate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}