package com.insurance.servlet;
import jakarta.servlet.ServletException; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*;
import java.io.IOException;
import com.insurance.dao.PolicyDAOImpl; @WebServlet("/deletePolicy")
public class DeletePolicyServlet extends HttpServlet {
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
 
new PolicyDAOImpl().deletePolicy(id); response.sendRedirect(request.getContextPath() + "/viewPolicy");
}
}
