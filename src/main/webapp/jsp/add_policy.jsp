<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Insurance Policy | InsureCare</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f4f7;
            margin: 0;
            padding: 40px;
        }
        .container {
            width: 450px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
        }
        h2 {
            text-align: center;
            color: #263238;
        }
        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }
        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            box-sizing: border-box;
        }
        button {
            width: 100%;
            margin-top: 25px;
            padding: 12px;
            background: #1565c0;
            color: white;
            border: none;
            cursor: pointer;
        }
    </style>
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
    <h2>Add Insurance Policy</h2>
    <div class="form-wrapper">
    <form action="${pageContext.request.contextPath}/addPolicy" method="post" novalidate>
        <label>Policy Name</label>
        <input type="text" name="policyName" required maxlength="100">
        <label>Policy Type</label>
        <select name="policyType" required>
            <option value="">Select Type</option>
            <option value="Life">Life Insurance</option>
            <option value="Health">Health Insurance</option>
            <option value="Vehicle">Vehicle Insurance</option>
            <option value="Travel">Travel Insurance</option>
        </select>
        <label>Customer Name</label>
        <input type="text" name="customerName" required maxlength="100">
        <label>Premium Amount</label>
        <input type="number" name="premiumAmount" required min="0.01" step="0.01">
        <label>Duration (Years)</label>
        <input type="number" name="durationYears" required min="1" max="100">
        <label>Start Date</label>
        <input type="date" name="startDate" required>
        <button type="submit">Add Policy</button>
    </form>
    </div>
</div>
</body>

</html>
