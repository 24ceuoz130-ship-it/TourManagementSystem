package com.tour.servlet;

import com.tour.dao.BookingDAO;
import com.tour.dao.PaymentDAO;
import com.tour.model.Booking;
import com.tour.model.Payment;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {
    
    private PaymentDAO paymentDAO = new PaymentDAO();
    private BookingDAO bookingDAO = new BookingDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null || action.equals("list")) {
            listPayments(request, response);
        } else if (action.equals("add")) {
            showAddForm(request, response);  // FIXED - Added this
        } else if (action.equals("edit")) {
            showEditForm(request, response);  // Added for consistency
        } else if (action.equals("delete")) {
            deletePayment(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action.equals("add")) {
            addPayment(request, response);
        } else if (action.equals("updateStatus")) {
            updatePaymentStatus(request, response);
        }
    }

    private void listPayments(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            List<Payment> payments = paymentDAO.getAllPayments();
            request.setAttribute("payments", payments);
            request.getRequestDispatcher("/payments/list.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error listing payments: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Error: " + e.getMessage());
        }
    }

    // FIXED - Added this method
    private void showAddForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            request.getRequestDispatcher("/payments/add.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error showing add form: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading form");
        }
    }

    // Added for consistency
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Payment payment = paymentDAO.getPaymentById(id);
            
            if (payment != null) {
                request.setAttribute("payment", payment);
                request.getRequestDispatcher("/payments/edit.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Payment not found");
            }
        } catch (Exception e) {
            System.err.println("Error showing edit form: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading form");
        }
    }

    private void addPayment(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String bookingIdStr = request.getParameter("bookingId");
        String amountStr = request.getParameter("amount");
        String method = request.getParameter("method");
        String status = request.getParameter("status");
        
        if (bookingIdStr == null || bookingIdStr.isEmpty() || 
            amountStr == null || amountStr.isEmpty() ||
            method == null || method.isEmpty() ||
            status == null || status.isEmpty()) {
            
            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("/payments/add.jsp").forward(request, response);
            return;
        }
        
        try {
            int bookingId = Integer.parseInt(bookingIdStr);
            BigDecimal amount = new BigDecimal(amountStr);
            
            Booking booking = bookingDAO.getBookingById(bookingId);
            if (booking == null) {
                request.setAttribute("error", "Booking not found!");
                request.getRequestDispatcher("/payments/add.jsp").forward(request, response);
                return;
            }
            
            Payment payment = new Payment(bookingId, amount, method, status);
            
            if (paymentDAO.addPayment(payment)) {
                System.out.println("✅ Payment recorded successfully");
                response.sendRedirect(request.getContextPath() + "/payment?action=list");
            } else {
                System.err.println("❌ Failed to record payment");
                request.setAttribute("error", "Failed to record payment");
                request.getRequestDispatcher("/payments/add.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error recording payment: " + e.getMessage());
            request.setAttribute("error", "Invalid number format!");
            request.getRequestDispatcher("/payments/add.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error recording payment: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/payments/add.jsp").forward(request, response);
        }
    }

    private void updatePaymentStatus(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int paymentId = Integer.parseInt(request.getParameter("paymentId"));
            String status = request.getParameter("status");
            
            if (paymentDAO.updatePaymentStatus(paymentId, status)) {
                System.out.println("✅ Payment status updated");
                response.sendRedirect(request.getContextPath() + "/payment?action=list");
            } else {
                response.sendRedirect(request.getContextPath() + "/payment?action=list&error=Failed to update payment");
            }
        } catch (Exception e) {
            System.err.println("Error updating payment status: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Error: " + e.getMessage());
        }
    }

    private void deletePayment(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (paymentDAO.deletePayment(id)) {
                System.out.println("✅ Payment deleted successfully");
                response.sendRedirect(request.getContextPath() + "/payment?action=list");
            } else {
                response.sendRedirect(request.getContextPath() + "/payment?action=list&error=Failed to delete payment");
            }
        } catch (Exception e) {
            System.err.println("Error deleting payment: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Error: " + e.getMessage());
        }
    }
}