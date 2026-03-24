package com.tour.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Authentication Filter
 * Checks if user is logged in before accessing protected resources
 */
@WebFilter({"/customer/*", "/customer"})
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        HttpSession session = httpRequest.getSession(false);

        // Check if user is logged in
        if (session == null || session.getAttribute("userId") == null) {
            System.out.println("⚠️ Unauthorized access attempt to protected resource");
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
            return;
        }

        // Check if user is not admin (customer only)
        String userRole = (String) session.getAttribute("userRole");
        if ("ADMIN".equals(userRole)) {
            System.out.println("⚠️ Admin tried to access customer pages");
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/");
            return;
        }

        // User is authenticated and is a customer
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}