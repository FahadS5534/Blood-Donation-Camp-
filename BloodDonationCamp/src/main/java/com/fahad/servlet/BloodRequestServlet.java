package com.fahad.servlet;

import com.fahad.dao.BloodRequestDAO;
import com.fahad.model.BloodRequest;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/bloodRequest")
public class BloodRequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        BloodRequestDAO requestDAO = new BloodRequestDAO();
        List<BloodRequest> requests = requestDAO.getAllRequests();
        request.setAttribute("bloodRequests", requests);
        request.getRequestDispatcher("blood-request.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String bloodType = request.getParameter("bloodType");
            String unitsStr = request.getParameter("units");
            String patientName = request.getParameter("patientName");
            String hospitalName = request.getParameter("hospitalName");
            String urgency = request.getParameter("urgency");

            int units = Integer.parseInt(unitsStr);

            BloodRequest bloodRequest = new BloodRequest(bloodType, units, patientName, hospitalName, urgency);

            BloodRequestDAO requestDAO = new BloodRequestDAO();
            if (requestDAO.createRequest(bloodRequest)) {
                request.setAttribute("success", "Blood request created successfully!");
            } else {
                request.setAttribute("error", "Failed to create request.");
            }
            
            List<BloodRequest> requests = requestDAO.getAllRequests();
            request.setAttribute("bloodRequests", requests);
            request.getRequestDispatcher("blood-request.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Invalid input. Please check your data.");
            request.getRequestDispatcher("blood-request.jsp").forward(request, response);
        }
    }
}
