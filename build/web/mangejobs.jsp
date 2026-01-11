<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Jobs</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
        }
        .container {
            max-width: 1200px;
            margin: 20px auto;
            padding: 20px;
            background: white;
            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
            border-radius: 8px;
        }
        .header {
            text-align: center;
            padding-bottom: 20px;
            border-bottom: 1px solid #ddd;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: block;
            font-weight: bold;
        }
        .form-group input,
        .form-group textarea {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }
        .btn {
            padding: 10px 20px;
            color: white;
            background-color: #3498db;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #2980b9;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        table th,
        table td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }
        table th {
            background-color: #f4f4f9;
        }
        .action-btn {
            padding: 5px 10px;
            color: white;
            background-color: #e74c3c;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .action-btn:hover {
            background-color: #c0392b;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Job Management</h2>
        <table>
            <tr>
                <th>job_title</th>
                <th>company_name</th>
                <th>location</th>
                <th>description</th>
                <th>salary</th>
            </tr>

            <%
                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM jobs");

                    while (rs.next()) {
                        String s1 = rs.getString("job_title");
                        String s2 = rs.getString("company_name");
                        String s3 = rs.getString("location");
                        String s4 = rs.getString("description");
                        String s5 = rs.getString("salary");
                        
            %>
            <tr>
                <td><%= s1 %></td>
                <td><%= s2 %></td>
                <td><%= s3 %></td>
                <td><%= s4 %></td>
                <td><%= s5 %></td>
                
                <td>
                    <form method="post" action="mangejobs">
                        <input type="hidden" name="job_title" value="<%= s1 %>">
                        <input type="hidden" name="company_name" value="<%= s2 %>">
                        <input type="hidden" name="location" value="<%= s3 %>">
                        <input type="hidden" name="descripton" value="<%= s4 %>">
                        <input type="hidden" name="salary" value="<%= s5 %>">
                        <button type="submit" name="action" value="dlt" class=" btn-delete">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                    con.close();
                } catch (Exception e) {
                    out.println("Error: " + e.getMessage());
                }
            %>
        </table>

        <h3>Add New Job</h3>
        <form method="post" action="mangejobs">
            <input type="text" name="job_title" placeholder="job_title" required>
            <input type="text" name="company_name" placeholder="company_name" required>
            <input type="text" name="location" placeholder="location" required>
            <input type="texta" name="description" placeholder="description" required>
            <input type="text" name="salary" placeholder="salary" required>
            <button type="submit" name="action" value="add" class="btn-add">Add job</button>
        </form>
        
         <h3>Update Job</h3>
        <form method="post" action="mangejobs">
            <input type="text" name="job_title" placeholder="job_title" required>
            <input type="text" name="company_name" placeholder="company_name">
            <input type="text" name="location" placeholder="location">
            <input type="texta" name="description" placeholder="description">
            <input type="text" name="salary" placeholder="salary">
            <button type="submit" name="action" value="update" class="btn-add">update job</button>
        </form>
    </div>
</body>
</html>
