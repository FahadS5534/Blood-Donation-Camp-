package com.fahad.servlet;

import com.fahad.dao.DonorDAO;
import com.fahad.model.Donor;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/donorRegistration")
public class DonorRegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("donor-registration.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        String dateOfBirthStr = request.getParameter("dateOfBirth");
        String bloodType = request.getParameter("bloodType");
        String weightStr = request.getParameter("weight");
        String healthStatus = request.getParameter("healthStatus");

        try {
            LocalDate dateOfBirth = LocalDate.parse(dateOfBirthStr);
            double weight = Double.parseDouble(weightStr);

            Donor donor = new Donor(userId, dateOfBirth, bloodType, weight);
            donor.setHealthStatus(healthStatus);

            DonorDAO donorDAO = new DonorDAO();
            if (donorDAO.registerDonor(donor)) {
                request.setAttribute("success", "Donor registration successful!");
                request.getRequestDispatcher("donor-registration.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Registration failed. Please try again.");
                request.getRequestDispatcher("donor-registration.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Invalid input. Please check your data.");
            request.getRequestDispatcher("donor-registration.jsp").forward(request, response);
        }
    }
}
