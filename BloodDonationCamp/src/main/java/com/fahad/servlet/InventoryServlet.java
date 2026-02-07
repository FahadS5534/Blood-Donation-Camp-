package com.fahad.servlet;

import com.fahad.dao.BloodInventoryDAO;
import com.fahad.model.BloodInventory;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/inventory")
public class InventoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        BloodInventoryDAO inventoryDAO = new BloodInventoryDAO();
        List<BloodInventory> inventories = inventoryDAO.getAllInventory();
        request.setAttribute("inventories", inventories);
        request.getRequestDispatcher("inventory.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String bloodType = request.getParameter("bloodType");
        String unitsStr = request.getParameter("units");

        try {
            int units = Integer.parseInt(unitsStr);
            BloodInventoryDAO inventoryDAO = new BloodInventoryDAO();

            if ("add".equals(action)) {
                if (inventoryDAO.addUnits(bloodType, units)) {
                    request.setAttribute("success", "Units added successfully!");
                } else {
                    request.setAttribute("error", "Failed to add units.");
                }
            } else if ("remove".equals(action)) {
                if (inventoryDAO.removeUnits(bloodType, units)) {
                    request.setAttribute("success", "Units removed successfully!");
                } else {
                    request.setAttribute("error", "Insufficient units or operation failed.");
                }
            }

            List<BloodInventory> inventories = inventoryDAO.getAllInventory();
            request.setAttribute("inventories", inventories);
            request.getRequestDispatcher("inventory.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Invalid input. Please check your data.");
            request.getRequestDispatcher("inventory.jsp").forward(request, response);
        }
    }
}
