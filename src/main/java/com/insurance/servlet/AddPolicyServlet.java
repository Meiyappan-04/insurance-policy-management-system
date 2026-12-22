package com.insurance.servlet;

import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.insurance.dao.PolicyDAO;
import com.insurance.model.Policy;

public class AddPolicyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private PolicyDAO policyDAO;
    @Override
    public void init() {
        policyDAO = new PolicyDAO();
    }
    private void showError(HttpServletRequest request,HttpServletResponse response,String message)
    		throws ServletException, IOException {
    	request.setAttribute("errorMessage", message);
    	request.getRequestDispatcher("/jsp/error.jsp")
    	.forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Retrieve form values
            String policyName = request.getParameter("policyName");
            String policyType = request.getParameter("policyType");
            String customerName = request.getParameter("customerName");
            String premiumInput = request.getParameter("premiumAmount");
            String durationInput = request.getParameter("durationYears");
            String dateInput = request.getParameter("startDate");
            // Validate required text fields
            if (policyName == null || policyName.trim().isEmpty()
                    || policyType == null || policyType.trim().isEmpty()
                    || customerName == null || customerName.trim().isEmpty()) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Policy name, type, and customer name are required."
                );
                return;
            }
            // Validate maximum text lengths
            if (policyName.trim().length() > 100
                    || customerName.trim().length() > 100
                    || policyType.trim().length() > 50) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "One or more text fields exceed the allowed length."
                );
                return;
            }
            // Validate numeric fields
            double premiumAmount;
            int durationYears;
            try {
                premiumAmount = Double.parseDouble(premiumInput);
                durationYears = Integer.parseInt(durationInput);
                if (!Double.isFinite(premiumAmount)
                        || premiumAmount <= 0
                        || durationYears <= 0
                        || durationYears > 100) {
                    response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Enter a valid premium and a duration between 1 and 100 years."
                    );
                    return;
                }
            } catch (NumberFormatException e) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Enter valid numeric values for premium and duration."
                );
                return;
            }
            // Validate start date
            if (dateInput == null || dateInput.trim().isEmpty()) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Start date is required."
                );
                return;
            }
            Date startDate;
            try {
                startDate = Date.valueOf(dateInput);
            } catch (IllegalArgumentException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Enter a valid start date.");
                return;
            }
            // Create Policy object after validation
            Policy policy = new Policy(
                policyName.trim(),
                policyType.trim(),
                customerName.trim(),
                premiumAmount,
                durationYears,
                startDate
            );
            // Insert policy into database
            boolean result = policyDAO.addPolicy(policy);
            if (result) {
                response.sendRedirect(
                    request.getContextPath() + "/viewPolicies"
                );
            } else {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to add policy."
                );
            }
        } catch (IllegalArgumentException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid policy details. Please check your inputs."
            );
        }
    }
}
