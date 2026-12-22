
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error - InsureCare</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <nav class="navbar">
        <h2>InsureCare</h2>
        <div>
            <a href="${pageContext.request.contextPath}/viewPolicies">
                Policies
            </a>
            <a href="${pageContext.request.contextPath}/jsp/add_policy.jsp">
                Add Policy
            </a>
        </div>
    </nav>

    <div class="form-wrapper" style="text-align: center;">

        <h2 style="color: #dc3545;">Something went wrong!</h2>

        <p>
            <%= request.getAttribute("errorMessage") != null
                ? request.getAttribute("errorMessage")
                : "An unexpected error occurred. Please try again." %>
        </p>

        <br>

        <a href="${pageContext.request.contextPath}/viewPolicies"
           class="btn">
            Back to Policies
        </a>

    </div>

</div>

</body>
</html>
