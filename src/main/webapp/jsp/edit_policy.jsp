
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.insurance.model.Policy" %>

<%
Policy policy = (Policy) request.getAttribute("policy");
%>

<%!
    private static String esc(Object o) {
        return o == null ? "" : o.toString().replace("&", "&amp;").replace("<", "&lt;")
            .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Policy</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">

    <nav class="navbar">
        <h2>InsureCare</h2>

        <div>
            <a href="${pageContext.request.contextPath}/viewPolicies">Policies</a>
            <a href="${pageContext.request.contextPath}/jsp/add_policy.jsp">Add Policy</a>
        </div>
    </nav>
<h2>Update Insurance Policy</h2>

<form action="<%= request.getContextPath() %>/updatePolicy" method="post" novalidate>

    <input type="hidden" name="policyId" value="<%= policy.getPolicyId() %>">

    Policy Name:
    <input type="text" name="policyName" value="<%= esc(policy.getPolicyName()) %>" required maxlength="100"><br><br>

    Policy Type:
    <input type="text" name="policyType" value="<%= esc(policy.getPolicyType()) %>" required><br><br>

    Customer Name:
    <input type="text" name="customerName" value="<%= esc(policy.getCustomerName()) %>" required maxlength="100"><br><br>

    Premium Amount:
    <input type="number" step="0.01" name="premiumAmount" value="<%= policy.getPremiumAmount() %>" required min="0.01" step="0.01"><br><br>

    Duration:
    <input type="number" name="durationYears" value="<%= policy.getDurationYears() %>" required min="1" max="100"><br><br>

    Start Date:
    <input type="date" name="startDate" value="<%= policy.getStartDate() %>" required><br><br>

    <button type="submit">Update Policy</button>

</form>
</div>
</body>
</html>
