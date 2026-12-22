package com.insurance.servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.insurance.dao.PolicyDAO;
import com.insurance.model.Policy;

@WebServlet("/viewPolicies")
public class ViewPolicyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private PolicyDAO policyDAO;
    @Override
    public void init() {
        policyDAO = new PolicyDAO();
    }
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException, IOException {
        List<Policy> policies = policyDAO.getAllPolicies();
        request.setAttribute("policies", policies);
        request.getRequestDispatcher("/jsp/view_policy.jsp").forward(request, response);
    }
}
