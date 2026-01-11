<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Apply for Job</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            background-color: #f8f9fa;
            padding: 50px;
        }
        .apply-form {
            max-width: 500px;
            margin: auto;
            padding: 20px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }
        input, textarea {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        button {
            background-color: #28a745;
            color: white;
            padding: 10px;
            border: none;
            cursor: pointer;
            border-radius: 5px;
        }
        button:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>

<%
    // Check if user is logged in
    String userEmail = (String) session.getAttribute("user_email");

    if (userEmail == null) {
        // Redirect to login or register page if not logged in
        response.sendRedirect("register.jsp"); 
        return;
    }

    // Get the job ID from the request
    String jobId = request.getParameter("job_id");
%>

<div class="apply-form">
    <h2>Apply for Job</h2>
    <form action="submit_application.jsp" method="post">
        <input type="hidden" name="job_id" value="<%= jobId %>">
        <input type="text" name="name" placeholder="Your Name" required>
        <input type="email" name="email" value="<%= userEmail %>" readonly>
        <textarea name="resume" placeholder="Paste your resume here..." required></textarea>
        <button type="button" class="btn" onclick="location.href='submit_application.jsp';">Submit application</button>

    </form>
</div>

</body>
</html>
