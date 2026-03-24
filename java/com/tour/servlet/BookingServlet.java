package com.tour.servlet;

import com.tour.dao.BookingDAO;
import com.tour.dao.TourDAO;
import com.tour.dao.UserDAO;
import com.tour.model.Booking;
import com.tour.model.Tour;
import com.tour.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {
    
    private BookingDAO bookingDAO = new BookingDAO();
    private UserDAO userDAO = new UserDAO();
    private TourDAO tourDAO = new TourDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null || action.equals("list")) {
            listBookings(request, response);
        } else if (action.equals("add")) {
            showAddForm(request, response);  // FIXED - Added this
        } else if (action.equals("edit")) {
            showEditForm(request, response);  // Added for consistency
        } else if (action.equals("delete")) {
            deleteBooking(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action.equals("add")) {
            addBooking(request, response);
        } else if (action.equals("updateStatus")) {
            updateBookingStatus(request, response);
        }
    }

    private void listBookings(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            List<Booking> bookings = bookingDAO.getAllBookings();
            request.setAttribute("bookings", bookings);
            request.getRequestDispatcher("/bookings/list.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error listing bookings: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Error: " + e.getMessage());
        }
    }

    // FIXED - Added this method
    private void showAddForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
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
            Booking booking = bookingDAO.getBookingById(id);
            
            if (booking != null) {
                request.setAttribute("booking", booking);
                request.getRequestDispatcher("/bookings/edit.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Booking not found");
            }
        } catch (Exception e) {
            System.err.println("Error showing edit form: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading form");
        }
    }

    private void addBooking(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String userIdStr = request.getParameter("userId");
        String tourIdStr = request.getParameter("tourId");
        
        if (userIdStr == null || userIdStr.isEmpty() || 
            tourIdStr == null || tourIdStr.isEmpty()) {
            
            request.setAttribute("error", "User ID and Tour ID are required!");
            request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
            return;
        }
        
        try {
            int userId = Integer.parseInt(userIdStr);
            int tourId = Integer.parseInt(tourIdStr);
            
            User user = userDAO.getUserById(userId);
            Tour tour = tourDAO.getTourById(tourId);
            
            if (user == null) {
                request.setAttribute("error", "User not found!");
                request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
                return;
            }
            
            if (tour == null) {
                request.setAttribute("error", "Tour not found!");
                request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
                return;
            }
            
            Booking booking = new Booking(userId, tourId, "pending");
            
            if (bookingDAO.addBooking(booking)) {
                System.out.println("✅ Booking added successfully");
                response.sendRedirect(request.getContextPath() + "/booking?action=list");
            } else {
                System.err.println("❌ Failed to add booking");
                request.setAttribute("error", "Failed to create booking");
                request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error adding booking: " + e.getMessage());
            request.setAttribute("error", "Invalid ID format!");
            request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error adding booking: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/bookings/add.jsp").forward(request, response);
        }
    }

    private void updateBookingStatus(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int bookingId = Integer.parseInt(request.getParameter("bookingId"));
            String status = request.getParameter("status");
            
            if (bookingDAO.updateBookingStatus(bookingId, status)) {
                System.out.println("✅ Booking status updated");
                response.sendRedirect(request.getContextPath() + "/booking?action=list");
            } else {
                response.sendRedirect(request.getContextPath() + "/booking?action=list&error=Failed to update booking");
            }
        } catch (Exception e) {
            System.err.println("Error updating booking status: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Error: " + e.getMessage());
        }
    }

    private void deleteBooking(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (bookingDAO.deleteBooking(id)) {
                System.out.println("✅ Booking deleted successfully");
                response.sendRedirect(request.getContextPath() + "/booking?action=list");
            } else {
                response.sendRedirect(request.getContextPath() + "/booking?action=list&error=Failed to delete booking");
            }
        } catch (Exception e) {
            System.err.println("Error deleting booking: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Error: " + e.getMessage());
        }
    }
}