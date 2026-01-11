<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Application Submitted - Job Portal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background: url('img/img7.jpg') no-repeat center center fixed;
            background-size: cover;
        }
        .confirmation {
            background: rgba(255, 255, 255, 0.9);
            max-width: 600px;
            margin: 50px auto;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }
        .confirmation h2 {
            text-align: center;
            margin-bottom: 20px;
        }
        .confirmation p {
            font-size: 1.2rem;
            color: #333;
        }
        .confirmation .details {
            margin-top: 20px;
        }
        .confirmation .back-button {
            display: inline-block;
            padding: 10px 20px;
            background: #007BFF;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            margin-top: 30px;
            text-align: center;
        }
        .confirmation .back-button:hover {
            background: #0056b3;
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
        .footer .social-icons {
            margin-top: 10px;
        }
        .footer .social-icons a {
            color: white;
            margin: 0 10px;
            font-size: 20px;
            transition: 0.3s;
        }
        .footer .social-icons a:hover {
            color: #f39c12;
        }

    </style>
</head>
<body>
    <div class="confirmation">
        <h2>Application Submitted Successfully!</h2>
        <% 
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String resume = request.getParameter("resume");
            String jobId = request.getParameter("jobId");
            
            // Here you can save the application data to the database or a file if needed.
            // For now, we'll just display the application details for confirmation.

            // Sample data display (you can replace this with actual DB storage logic)
            String jobTitle = "Software Engineer"; // Replace with dynamic job title based on jobId
        %>

        <p>Thank you, <strong><%= name %></strong>, for applying for the position of <strong><%= jobTitle %></strong>.</p>
        <p>We have received your application details:</p>

        <div class="details">
            <p><strong>Name:</strong> <%= name %></p>
            <p><strong>Email:</strong> <%= email %></p>
            <p><strong>Resume:</strong> <%= resume %></p>
        </div>

        <a href="job.jsp" class="back-button">Back to Job Listings</a>
    </div>
</body>
</html>
