<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.insurance.model.Policy" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insurance Policies | InsureCare</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>
<div class="container">
    <!-- Navigation Bar -->
    <nav class="navbar">
        <h2>InsureCare</h2>
        <div>
            <a href="${pageContext.request.contextPath}/viewPolicies">Policies</a>
            <a href="${pageContext.request.contextPath}/jsp/add_policy.jsp">Add Policy</a>
        </div>
    </nav>
    <!-- Page Heading -->
    <h2 class="page-title">Insurance Policy Records</h2>
    <!-- Add Policy Button -->
    <div style="margin-bottom: 20px;">
        <a class="btn" href="${pageContext.request.contextPath}/jsp/add_policy.jsp">
            + Add New Policy
        </a>
    </div>
    <%
        List<Policy> policies = (List<Policy>) request.getAttribute("policies");
    %>
    <!-- Policy Records Table -->
    <div class="table-wrapper">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Policy Name</th>
                    <th>Policy Type</th>
                    <th>Customer Name</th>
                    <th>Premium</th>
                    <th>Duration</th>
                    <th>Start Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (policies != null && !policies.isEmpty()) {
                        for (Policy p : policies) {
                %>
                <tr>
                    <td><%= p.getPolicyId() %></td>
                    <td><%= p.getPolicyName() %></td>
                    <td><%= p.getPolicyType() %></td>
                    <td><%= p.getCustomerName() %></td>
                    <td><%= p.getPremiumAmount() %></td>
                    <td><%= p.getDurationYears() %> Years</td>
                    <td><%= p.getStartDate() %></td>
                    <td>
                        <a class="btn-edit" href="${pageContext.request.contextPath}/editPolicy?id=<%= p.getPolicyId() %>">
                            Edit
                        </a>
                         |
                        <a class="btn-delete" href="${pageContext.request.contextPath}/deletePolicy?id=<%= p.getPolicyId() %>" onclick="return confirm('Are you sure you want to delete this policy?');">
                            Delete
                        </a>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="8">No policies found.</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>

</div>

</body>
</html>
