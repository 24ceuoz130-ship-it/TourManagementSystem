package com.tour.servlet;

import com.tour.dao.UserDAO;
import com.tour.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet("/auth")
public class AuthServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("login".equals(action)) {
            login(request, response);
        } else if ("register".equals(action)) {
            register(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("logout".equals(action)) {
            logout(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/");
        }
    }

    /**
     * Handle user login
     */
    private void login(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            // Validate input
            if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
                request.setAttribute("error", "Username and password are required!");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            // Check user credentials
            User user = userDAO.getUserByUsername(username);

            if (user == null || !user.getPassword().equals(password)) {
                System.err.println("❌ Login failed for username: " + username);
                request.setAttribute("error", "Invalid username or password!");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("userFullName", user.getFullName());
            session.setAttribute("userRole", user.getRole());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes

            System.out.println("✅ Login successful for: " + username + " (Role: " + user.getRole() + ")");

            // Redirect based on role
            if ("ADMIN".equals(user.getRole())) {
                response.sendRedirect(request.getContextPath() + "/tour?action=list");
            } else {
                response.sendRedirect(request.getContextPath() + "/customer?action=dashboard");
            }

        } catch (Exception e) {
            System.err.println("Error during login: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            try {
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Handle user registration
     */
    private void register(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String username = request.getParameter("username");
            String fullName = request.getParameter("fullName");
            String password = request.getParameter("password");
            String confirmPassword = request.getParameter("confirmPassword");

            // Validate input
            if (username == null || username.trim().isEmpty() ||
                fullName == null || fullName.trim().isEmpty() ||
                password == null || password.trim().isEmpty() ||
                confirmPassword == null || confirmPassword.trim().isEmpty()) {
                request.setAttribute("error", "All fields are required!");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            // Check if passwords match
            if (!password.equals(confirmPassword)) {
                request.setAttribute("error", "Passwords do not match!");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            // Check if username already exists
            if (userDAO.getUserByUsername(username) != null) {
                request.setAttribute("error", "Username already exists!");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            // Create new user (as USER role by default)
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setFullName(fullName);
            newUser.setPassword(password);
            newUser.setRole("USER"); // Default role for new registrations

            // Add to database
            if (userDAO.addUser(newUser)) {
                System.out.println("✅ Registration successful for: " + username);
                request.setAttribute("success", "Registration successful! Please login with your credentials.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            } else {
                System.err.println("❌ Failed to register user: " + username);
                request.setAttribute("error", "Failed to create account. Please try again.");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
            }

        } catch (Exception e) {
            System.err.println("Error during registration: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            try {
                request.getRequestDispatcher("/register.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Handle logout
     */
    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            HttpSession session = request.getSession();
            String username = (String) session.getAttribute("username");
            
            session.invalidate();
            
            System.out.println("✅ Logout successful for: " + username);
            response.sendRedirect(request.getContextPath() + "/");
        } catch (Exception e) {
            System.err.println("Error during logout: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/");
        }
    }
}