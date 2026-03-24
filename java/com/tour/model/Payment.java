package com.tour.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Payment Model Class
 * Represents a payment made for a booking
 * 
 * RELATIONSHIPS:
 * - Many payments belong to ONE booking (booking_id is Foreign Key → bookings.id)
 * 
 * Database columns: id, booking_id, amount, method, status, payment_date
 */
public class Payment implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int id;
    private int bookingId;              // Foreign Key → bookings.id
    private BigDecimal amount;          // Payment amount in dollars
    private String method;              // Payment method (Credit Card, Debit Card, etc)
    private String status;              // completed, pending, failed
    private LocalDateTime paymentDate;  // When payment was made

    // ========== CONSTRUCTORS ==========
    
    /**
     * Default Constructor
     */
    public Payment() {
    }

    /**
     * Constructor for creating new payment
     */
    public Payment(int bookingId, BigDecimal amount, String method, String status) {
        this.bookingId = bookingId;
        this.amount = amount;
        this.method = method;
        this.status = status;
    }

    /**
     * Constructor with all fields
     */
    public Payment(int id, int bookingId, BigDecimal amount, String method, 
                   String status, LocalDateTime paymentDate) {
        this.id = id;
        this.bookingId = bookingId;
        this.amount = amount;
        this.method = method;
        this.status = status;
        this.paymentDate = paymentDate;
    }

    // ========== GETTERS & SETTERS ==========
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    // ========== UTILITY METHODS ==========
    
    /**
     * Check if payment is completed
     */
    public boolean isCompleted() {
        return "completed".equalsIgnoreCase(this.status);
    }

    /**
     * Check if payment is pending
     */
    public boolean isPending() {
        return "pending".equalsIgnoreCase(this.status);
    }

    /**
     * Check if payment is failed
     */
    public boolean isFailed() {
        return "failed".equalsIgnoreCase(this.status);
    }

    /**
     * Mark payment as completed
     */
    public void completePayment() {
        this.status = "completed";
    }

    /**
     * Mark payment as failed
     */
    public void failPayment() {
        this.status = "failed";
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", bookingId=" + bookingId +
                ", amount=$" + amount +
                ", method='" + method + '\'' +
                ", status='" + status + '\'' +
                ", paymentDate=" + paymentDate +
                '}';
    }
}