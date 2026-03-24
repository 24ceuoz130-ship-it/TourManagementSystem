package com.tour.servlet;

import com.tour.dao.TourDAO;
import com.tour.model.Tour;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/tour")
public class TourServlet extends HttpServlet {
    
    private TourDAO tourDAO = new TourDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null || action.equals("list")) {
            listTours(request, response);
        } else if (action.equals("add")) {
            showAddForm(request, response);  // NEW - Show add form
        } else if (action.equals("details")) {
            tourDetails(request, response);
        } else if (action.equals("edit")) {
            editTour(request, response);
        } else if (action.equals("delete")) {
            deleteTour(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action.equals("add")) {
            addTour(request, response);
        } else if (action.equals("update")) {
            updateTour(request, response);
        }
    }

    private void listTours(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            List<Tour> tours = tourDAO.getAllTours();
            request.setAttribute("tours", tours);
            request.getRequestDispatcher("/tours/list.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error listing tours: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading tours");
        }
    }

    // NEW METHOD - Show add form
    private void showAddForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            request.getRequestDispatcher("/tours/add.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error showing add form: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error loading form");
        }
    }

    private void addTour(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String location = request.getParameter("location");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        
        if (title == null || title.isEmpty() || 
            description == null || description.isEmpty() ||
            priceStr == null || priceStr.isEmpty() ||
            location == null || location.isEmpty() ||
            startDateStr == null || startDateStr.isEmpty() ||
            endDateStr == null || endDateStr.isEmpty()) {
            
            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("/tours/add.jsp").forward(request, response);
            return;
        }
        
        try {
            BigDecimal price = new BigDecimal(priceStr);
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);
            
            Tour tour = new Tour(title, description, price, location, startDate, endDate);
            
            if (tourDAO.addTour(tour)) {
                System.out.println("✅ Tour added successfully: " + title);
                response.sendRedirect(request.getContextPath() + "/tour?action=list");
            } else {
                request.setAttribute("error", "Failed to add tour");
                request.getRequestDispatcher("/tours/add.jsp").forward(request, response);
            }
        } catch (Exception e) {
            System.err.println("Error adding tour: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Invalid input format: " + e.getMessage());
            request.getRequestDispatcher("/tours/add.jsp").forward(request, response);
        }
    }

    private void tourDetails(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Tour tour = tourDAO.getTourById(id);
            
            if (tour != null) {
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/tours/details.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/tour?action=list");
            }
        } catch (Exception e) {
            System.err.println("Error getting tour details: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/tour?action=list");
        }
    }

    private void editTour(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Tour tour = tourDAO.getTourById(id);
            
            if (tour != null) {
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/tours/edit.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/tour?action=list");
            }
        } catch (Exception e) {
            System.err.println("Error editing tour: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/tour?action=list");
        }
    }

    private void updateTour(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String location = request.getParameter("location");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            BigDecimal price = new BigDecimal(priceStr);
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);
            
            Tour tour = new Tour(id, title, description, price, location, startDate, endDate);
            
            if (tourDAO.updateTour(tour)) {
                System.out.println("✅ Tour updated successfully: " + title);
                response.sendRedirect(request.getContextPath() + "/tour?action=list");
            } else {
                request.setAttribute("error", "Failed to update tour");
                request.setAttribute("tour", tour);
                request.getRequestDispatcher("/tours/edit.jsp").forward(request, response);
            }
        } catch (Exception e) {
            System.err.println("Error updating tour: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Invalid input format: " + e.getMessage());
            request.getRequestDispatcher("/tours/edit.jsp").forward(request, response);
        }
    }

    private void deleteTour(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            if (tourDAO.deleteTour(id)) {
                System.out.println("✅ Tour deleted successfully: ID " + id);
                response.sendRedirect(request.getContextPath() + "/tour?action=list");
            } else {
                response.sendRedirect(request.getContextPath() + "/tour?action=list&error=Failed to delete tour");
            }
        } catch (Exception e) {
            System.err.println("Error deleting tour: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/tour?action=list");
        }
    }
}