<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Jobs - Job Portal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: url('img/img11.jpg') no-repeat center center fixed;
            background-size: cover;
            margin: 0;
            padding: 0;
        }
        .navbar {
            background-color: rgba(0, 0, 0, 0.85);
            color: white;
            padding: 15px 5px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            width: 100%;
            position: fixed;
            top: 0;
            z-index: 1000;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
        }
        .navbar .logo a {
            color: #f39c12;
            text-decoration: none;
            font-size: 24px;
            font-weight: bold;
        }
        .navbar .menu a {
            color: white;
            text-decoration: none;
            font-size: 16px;
            margin: 0 15px;
            
        }
        .navbar .menu a:hover {
            color: #f39c12;
            text-decoration: underline;
        }
        .about-section {
            max-width: 900px;
            margin: 100px auto;
            text-align: center;
            padding: 50px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }
        
         /* Footer */
        .footer {
            background: rgba(0, 0, 0, 0.85);
            color: white;
            text-align: center;
            padding: 50px;
            position: fixed;
            bottom: 0;
            width: 100%;
        }
        .search-container {
            text-align: center;
            margin-top: 90px;
            padding: 20px;
            background: rgba(255, 255, 255, 0.9);
            max-width: 600px;
            margin-left: auto;
            margin-right: auto;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }
        .search-container input {
            padding: 10px;
            width: 80%;
            margin: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        .search-container button {
            padding: 10px 15px;
            background-color: #007BFF;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .search-container button:hover {
            background-color: #0056b3;
        }
        
        .job-listing {
            padding: 20px;
            background: white;
            border-radius: 10px;
            margin: 20px auto;
            width: 80%;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
            text-align: center;
        }
        .apply-button {
            padding: 10px 15px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-top: 10px;
            display: block !important;
            visibility: visible !important;
        }
        .apply-button:hover {
            background-color: #218838;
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
    <div class="navbar">
        <div class="logo">           
            <img src="img/logo.png" alt="CareerVista Logo" height="40" style="vertical-align: middle;">
            <span style="color: white;">Career</span><span style="color: #3498db">Vista</span>
        </div>
        <div class="menu">
            <a href="home.jsp">Home</a>
            <a href="about.jsp">About</a>
            <a href="job.jsp">Jobs</a>
            <a href="logincontact.jsp">Contact</a>
            
        </div>
    </div>
    <div class="search-container">
        <h2>Search for a Job</h2>
        <form action="job" >
            <input type="text" name="job_title" placeholder="Enter Job Title" required>
            <input type="text" name="location" placeholder="Enter Location" required>
            <button type="submit" value="search">Search</button>
        </form>
    </div>
    
    <!-- Jobs Section -->
    <div class="jobs">
        <div class="job-listings-container">
            <% 
                Connection con = null;
                Statement st = null;
                ResultSet rs = null;
                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    st = con.createStatement();
                    rs = st.executeQuery("SELECT * FROM jobs");

                    while (rs.next()) {
                        String jobTitle = rs.getString("job_title");
                        String companyName = rs.getString("company_name");
            %>
            <div class="job-listing">
                <h3><%= jobTitle %></h3>
                <p><strong>Location:</strong> <%= rs.getString("location") %></p>
                <p><strong>Company:</strong> <%= companyName %></p>
                <p><strong>Description:</strong> <%= rs.getString("description") %></p>
                <p><strong>Salary:</strong> <%= rs.getString("salary") %></p>
                <a href="loginapply.jsp?job_title=<%= jobTitle %>&company_name=<%= companyName %>" 
                   class="action-button apply-now">Apply Now</a>
            </div>
            <% 
                    }
                } catch (Exception e) {
                    out.println("<p>Error: " + e.getMessage() + "</p>");
                } finally {
                    if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
                    if (st != null) try { st.close(); } catch (SQLException ignored) {}
                    if (con != null) try { con.close(); } catch (SQLException ignored) {}
                }
            %>
        </div>
    </div>
    <!-- Footer -->
    <div class="footer">
        <p>&copy; 2025 CareerVista. All rights reserved.</p>
     </div>
</body>
</html>
