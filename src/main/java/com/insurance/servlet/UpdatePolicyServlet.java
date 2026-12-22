
package com.insurance.servlet;

import java.io.IOException;
import java.sql.Date;

import com.insurance.dao.PolicyDAO;
import com.insurance.model.Policy;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UpdatePolicyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private PolicyDAO dao = new PolicyDAO();

    // Display custom error page
    private void showError(HttpServletRequest request,
                           HttpServletResponse response,
                           String message)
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
            String idInput = request.getParameter("policyId");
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

                showError(request, response,
                    "Policy name, type, and customer name are required.");
                return;
            }

            // Validate text lengths
            if (policyName.trim().length() > 100
                    || customerName.trim().length() > 100
                    || policyType.trim().length() > 50) {

                showError(request, response,
                    "One or more text fields exceed the allowed length.");
                return;
            }

            // Validate numeric fields
            int policyId;
            double premiumAmount;
            int durationYears;

            try {

                policyId = Integer.parseInt(idInput);
                premiumAmount = Double.parseDouble(premiumInput);
                durationYears = Integer.parseInt(durationInput);

                if (policyId <= 0
                        || !Double.isFinite(premiumAmount)
                        || premiumAmount <= 0
                        || durationYears <= 0
                        || durationYears > 100) {

                    showError(request, response,
                        "Invalid policy ID, premium, or duration.");
                    return;
                }

            } catch (NumberFormatException e) {

                showError(request, response,
                    "Enter valid numeric values.");
                return;
            }

            // Validate start date
            if (dateInput == null || dateInput.trim().isEmpty()) {

                showError(request, response,
                    "Start date is required.");
                return;
            }

            Date startDate = Date.valueOf(dateInput);

            // Create Policy object
            Policy policy = new Policy();

            policy.setPolicyId(policyId);
            policy.setPolicyName(policyName.trim());
            policy.setPolicyType(policyType.trim());
            policy.setCustomerName(customerName.trim());
            policy.setPremiumAmount(premiumAmount);
            policy.setDurationYears(durationYears);
            policy.setStartDate(startDate);

            // Update database
            if (dao.updatePolicy(policy)) {

                response.sendRedirect(
                    request.getContextPath() + "/viewPolicies"
                );

            } else {

                showError(request, response,
                    "Policy not found or could not be updated.");
            }

        } catch (IllegalArgumentException e) {

            showError(request, response,
                "Invalid policy details. Please check your inputs.");
        }
    }
}
