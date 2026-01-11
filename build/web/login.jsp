<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Example credentials validation (replace with database validation)
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String loggedInUser = null;

    // Validate username and password
    if ("user".equals(username) && "password".equals(password)) {
        loggedInUser = username;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - CareerVista</title>
    <style>
        /* General Styling */
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background: url('img/img27.jpg') no-repeat center center fixed;
            background-size: cover;
        }
        .login-container {
            width: 100%;
            max-width: 400px;
            margin: 0 auto;
            padding: 20px;
            background: rgba(255, 255, 255, 0.8);
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
            margin-top: 100px;
        }
        .login-container h2 {
            text-align: center;
            margin-bottom: 20px;
        }
        .input-field {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 5px;
            border: 1px solid #ddd;
        }
        .btn {
            width: 100%;
            padding: 10px;
            background-color: #007BFF;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #0056b3;
        }
        .link {
            display: block;
            text-align: center;
            margin-top: 15px;
        }
        .link a {
            color: #007BFF;
            text-decoration: none;
        }
        .link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="login-container">
        <h2>Login to Job Portal</h2>
        <%
            if (loggedInUser != null) {
        %>
            <p>Welcome, <%= loggedInUser %>!</p>
            <form action="login.jsp" method="POST">
                <button type="submit" class="btn">Logout</button>
            </form>
        <%
            } else {
        %>
            <form action="login.jsp" method="POST">
                <input type="text" name="username" class="input-field" placeholder="Username" required>
                <input type="password" name="password" class="input-field" placeholder="Password" required>
                <button type="button" class="btn" onclick="location.href='loginhome.jsp';">Login</button>

                
            </form>
            <div class="link">
                <p>Don't have an account? <a href="register.jsp">Register here</a></p>
                <a href="home.jsp">Back to home</a>
            </div>
        <%
            }
        %>
    </div>

</body>
</html>
