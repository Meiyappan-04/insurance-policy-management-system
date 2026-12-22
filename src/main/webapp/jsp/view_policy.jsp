<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.insurance.model.Policy" %>

<%!
    private static String esc(Object o) {
        return o == null ? "" : o.toString().replace("&", "&amp;").replace("<", "&lt;")
            .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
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
                    <td><%= esc(p.getPolicyName()) %></td>
                    <td><%= esc(p.getPolicyType()) %></td>
                    <td><%= esc(p.getCustomerName()) %></td>
                    <td><%= p.getPremiumAmount() %></td>
                    <td><%= p.getDurationYears() %> Years</td>
                    <td><%= p.getStartDate() %></td>
                    <td>
                        <a class="btn-edit" href="${pageContext.request.contextPath}/editPolicy?id=<%= p.getPolicyId() %>">
                            Edit
                        </a>
                         |
                        <form action="${pageContext.request.contextPath}/deletePolicy" method="post" style="display:inline" onsubmit="return confirm('Are you sure you want to delete this policy?');">
                            <input type="hidden" name="id" value="<%= p.getPolicyId() %>">
                            <button type="submit" class="btn-delete" style="border:0;cursor:pointer">Delete</button>
                        </form>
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
