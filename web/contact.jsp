<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*, javax.servlet.http.*, javax.servlet.*" %>
<%
    // Check if the user is logged in
    String loggedInUser = (String) session.getAttribute("userEmail");

    if (loggedInUser == null) {
        // Redirect to login page if not logged in
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact Us - Job Portal</title>
    <style>
        /* General Styling */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            padding: 0;
            background: url('img/img11.jpg') no-repeat center center fixed;
            background-size: cover;
            color: #333;
        }

        /* Navbar Styling */
        .navbar {
            background-color: rgba(0, 0, 0, 0.85);
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            width: 100%;
            position: fixed;
            top: 0;
            z-index: 1000;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
        }
        .navbar .logo a, .navbar a {
            color: white;
            text-decoration: none;
            font-size: 17px;
            margin: 0 15px;
            transition: 0.3s;
        }
        .navbar .logo a {
            font-size: 22px;
            font-weight: bold;
        }
        .navbar a:hover {
            color: #f39c12;
            text-decoration: underline;
        }
        .navbar div {
            display: flex;
            flex-wrap: nowrap;
        }

        /* Contact Section */
        .contact {
            padding: 70px 20px;
            background: rgba(255, 255, 255, 0.8);
            margin: 80px auto;
            max-width: 900px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            text-align: center;
        }
        .contact h1 {
            font-size: 2.8rem;
            color: #1e1e1e;
            margin-bottom: 40px;
            font-weight: 600;
        }
        .contact-form {
            display: flex;
            flex-direction: column;
            gap: 25px;
        }
        .contact-form label {
            font-size: 1.2rem;
            color: #555;
            font-weight: 500;
            text-align: left;
        }
        .contact-form input,
        .contact-form textarea {
            padding: 15px;
            border: 1px solid #ccc;
            border-radius: 8px;
            font-size: 1rem;
            width: 100%;
            box-sizing: border-box;
            transition: border-color 0.3s ease;
        }
        .contact-form input:focus,
        .contact-form textarea:focus {
            border-color: #007BFF;
            outline: none;
        }
        .contact-form textarea {
            resize: none;
            min-height: 150px;
        }
        .contact-form button {
            padding: 12px 25px;
            background-color: #007BFF;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 1.1rem;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }
        .contact-form button:hover {
            background-color: #0056b3;
        }

        
         /* Footer */
        .footer {
            background: rgba(0, 0, 0, 0.85);
            color: white;
            text-align: center;
            padding: 10px;
            position: fixed;
            bottom: 0;
            width: 100%;
        }

    </style>
</head>
<body>
    <!-- Navbar -->
    <div class="navbar">
        <div class="logo">
            <img src="img/logo.png" alt="CareerVista Logo" height="40" style="vertical-align: middle;">
            <span style="color: white;">Career</span><span style="color: #3498db">Vista</span>
        </div>
        <div>
            <a href="home.jsp">Home</a>
            <a href="about.jsp">About</a>
            <a href="job.jsp">Jobs</a>
            <a href="contact.jsp">Contact</a>
            <% if (loggedInUser != null) { %>
                <a href="logout.jsp">Logout</a>
            <% } else { %>
                <a href="login.jsp">Login</a>
            <% } %>
        </div>
    </div>

    <!-- Contact Section -->
    <div class="contact">
        <h1>Contact Us</h1>
        <form class="contact-form" action="contact" method="post">
            <label for="name">Your Name</label>
            <input type="text" id="name" name="name" placeholder="Enter your name" required>

            <label for="email">Your Email</label>
            <input type="email" id="email" name="email" value="<%= loggedInUser %>" readonly required>

            <label for="message">Your Message</label>
            <textarea id="message" name="message" placeholder="Write your message here" required></textarea>

            <button type="submit">Send Message</button>
        </form>
    </div>

    <!-- Footer -->
    <div class="footer">
        <p>&copy; 2025 CareerVista. All rights reserved.</p>
        
    </div>
</body>
</html>
