package com.tour.servlet;

import com.tour.dao.BookingDAO;
import com.tour.dao.TourDAO;
import com.tour.model.Booking;
import com.tour.model.Tour;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * Customer Servlet
 * Handles customer-specific requests (dashboard, browse tours, bookings)
 */
@WebServlet("/customer")
public class CustomerServlet extends HttpServlet {

    private TourDAO tourDAO;
    private BookingDAO bookingDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        tourDAO = new TourDAO();
        bookingDAO = new BookingDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null || "dashboard".equals(action)) {
            showDashboard(request, response);
        } else if ("browse-tours".equals(action)) {
            browseTours(request, response);
        } else if ("my-bookings".equals(action)) {
            myBookings(request, response);
        } else {
            showDashboard(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("book-tour".equals(action)) {
            showBookingForm(request, response);
        } else if ("confirm-booking".equals(action)) {
            confirmBooking(request, response);
        } else {
            showDashboard(request, response);
        }
    }

    /**
     * Show customer dashboard
     */
    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.getRequestDispatcher("/customer/dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error showing dashboard: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Browse all available tours
     */
    private void browseTours(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Tour> tours = tourDAO.getAllTours();
            request.setAttribute("tours", tours);
            request.getRequestDispatcher("/customer/browse-tours.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error browsing tours: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Show booking form for selected tour
     */
    private void showBookingForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int tourId = Integer.parseInt(request.getParameter("tourId"));
            Tour tour = tourDAO.getTourById(tourId);

            if (tour != null) {
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/customer/book-tour.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Tour not found!");
                response.sendRedirect(request.getContextPath() + "/customer?action=browse-tours");
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid tour ID");
            response.sendRedirect(request.getContextPath() + "/customer?action=browse-tours");
        } catch (Exception e) {
            System.err.println("Error showing booking form: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Confirm and save booking
     */
    private void confirmBooking(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            Integer userId = (Integer) session.getAttribute("userId");
            
            if (userId == null) {
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                return;
            }

            int tourId = Integer.parseInt(request.getParameter("tourId"));
            String numPersonsStr = request.getParameter("numPersons");

            // Validate input
            if (numPersonsStr == null || numPersonsStr.isEmpty()) {
                request.setAttribute("error", "Number of persons is required!");
                Tour tour = tourDAO.getTourById(tourId);
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/customer/book-tour.jsp").forward(request, response);
                return;
            }

            int numPersons = Integer.parseInt(numPersonsStr);

            if (numPersons < 1) {
                request.setAttribute("error", "Number of persons must be at least 1!");
                Tour tour = tourDAO.getTourById(tourId);
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/customer/book-tour.jsp").forward(request, response);
                return;
            }

            // Create booking
            Booking booking = new Booking();
            booking.setUserId(userId);
            booking.setTourId(tourId);
            booking.setBookingDate(LocalDate.now().toString()); // FIXED: Convert LocalDate to String
            booking.setStatus("pending");

            // Save booking
            if (bookingDAO.addBooking(booking)) {
                System.out.println("✅ Booking confirmed for user " + userId + " on tour " + tourId);
                response.sendRedirect(request.getContextPath() + "/customer?action=my-bookings");
            } else {
                System.err.println("❌ Failed to create booking");
                request.setAttribute("error", "Failed to create booking. Please try again.");
                Tour tour = tourDAO.getTourById(tourId);
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/customer/book-tour.jsp").forward(request, response);
            }

        } catch (NumberFormatException e) {
            System.err.println("Invalid input format: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/customer?action=browse-tours");
        } catch (Exception e) {
            System.err.println("Error confirming booking: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Show customer's bookings
     */
    private void myBookings(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            Integer userId = (Integer) session.getAttribute("userId");

            if (userId == null) {
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                return;
            }

            List<Booking> bookings = bookingDAO.getBookingsByUserId(userId);
            request.setAttribute("bookings", bookings);
            request.getRequestDispatcher("/customer/my-bookings.jsp").forward(request, response);

        } catch (Exception e) {
            System.err.println("Error loading bookings: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}