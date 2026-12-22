package com.insurance.servlet;

import java.io.IOException;
import com.insurance.dao.PolicyDAO;
import com.insurance.model.Policy;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class EditPolicyServlet extends HttpServlet {

    private PolicyDAO dao = new PolicyDAO();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Policy policy = dao.getPolicyById(id);

        if (policy == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("policy", policy);
        request.getRequestDispatcher("/jsp/edit_policy.jsp")
                .forward(request, response);
    }
}