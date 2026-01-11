<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Users</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
        }
        .container {
            max-width: 900px;
            margin: 50px auto;
            padding: 20px;
            background-color: white;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            border-radius: 8px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        table, th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #3498db;
            color: white;
        }
        .btn {
            padding: 8px 15px;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn-edit {
            background-color: #f39c12;
        }
        .btn-delete {
            background-color: #e74c3c;
        }
        .btn:hover {
            opacity: 0.8;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>User Management</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Full Name</th>
                <th>Username</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Gender</th>
                <th>Address</th>
                <th>Actions</th>
            </tr>
            <%
                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM user");

                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String fname = rs.getString("fname");
                        String username = rs.getString("username");
                        String email = rs.getString("email");
                        String phone_number = rs.getString("phone_number");
                        String gender = rs.getString("gender");
                        String address = rs.getString("address");
                        
            %>
            <tr>
                <td><%= id %></td>
                <td><%= fname %></td>
                <td><%= username %></td>
                <td><%= email %></td>
                <td><%= phone_number %></td>
                <td><%= gender %></td>
                <td><%= address %></td>
                <td>
                    <form method="post" action="manageUser" enctype="multipart/form-data">
                        <input type="hidden" name="id" value="<%= id %>">
                        <button type="submit" name="action" value="update" class="btn btn-edit">Edit</button>
                        <button type="submit" name="action" value="dlt" class="btn btn-delete">Delete</button>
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

        <h3>Add New User</h3>
        <form method="post" action="manageUser" enctype="multipart/form-data">
            <input type="text" name="fname" placeholder="Full Name" required>
            <input type="text" name="username" placeholder="Username" required>
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>
            <input type="text" name="phone_number" placeholder="Phone Number" required pattern="\d{10}">
            <select name="gender" required>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>
            <input type="text" name="address" placeholder="Address" required>
            
            <button type="submit" class="btn">Add User</button>
        </form>
    </div>
</body>
</html>
