package com.fahad.servlet;

import com.fahad.dao.DonationDAO;
import com.fahad.dao.BloodInventoryDAO;
import com.fahad.model.Donation;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/recordDonation")
public class RecordDonationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("record-donation.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            int donorId = Integer.parseInt(request.getParameter("donorId"));
            String bloodType = request.getParameter("bloodType");
            String unitsStr = request.getParameter("units");
            String hospitalName = request.getParameter("hospitalName");
            String notes = request.getParameter("notes");

            int units = Integer.parseInt(unitsStr);

            Donation donation = new Donation(donorId, bloodType, units, "Pending", hospitalName);
            donation.setNotes(notes);

            DonationDAO donationDAO = new DonationDAO();
            if (donationDAO.recordDonation(donation)) {
                // Add to blood inventory
                BloodInventoryDAO inventoryDAO = new BloodInventoryDAO();
                inventoryDAO.addUnits(bloodType, units);
                
                request.setAttribute("success", "Donation recorded successfully!");
                request.getRequestDispatcher("record-donation.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Failed to record donation.");
                request.getRequestDispatcher("record-donation.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Invalid input. Please check your data.");
            request.getRequestDispatcher("record-donation.jsp").forward(request, response);
        }
    }
}
