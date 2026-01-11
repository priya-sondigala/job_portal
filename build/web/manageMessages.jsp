<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Messages</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
        }
        .container {
            max-width: 900px;
            margin: 40px auto;
            padding: 20px;
            background: white;
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
            border-radius: 8px;
        }
        h2 {
            text-align: center;
            color: #333;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        table th, table td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }
        table th {
            background-color: #f8f9fa;
            font-weight: bold;
        }
        .btn {
            padding: 8px 15px;
            color: white;
            background-color: #3498db;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        .btn:hover {
            background-color: #2980b9;
        }
        .form-group {
            margin-top: 20px;
        }
        .form-group label {
            display: block;
            font-weight: bold;
            margin-bottom: 5px;
        }
        .form-group textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            margin-bottom: 10px;
        }
        .response {
            font-size: 14px;
            color: #555;
            background: #eef;
            padding: 10px;
            border-radius: 5px;
            margin-top: 10px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>User Messages</h2>
        <table>
            <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Message</th>
                <th>Response</th>
                <th>Action</th>
            </tr>
            <%
                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM contact_message");

                    while (rs.next()) {
                        String name = rs.getString("name");
                        String email = rs.getString("email");
                        String message = rs.getString("message");

                        // Fetch response for this email
                        PreparedStatement ps = con.prepareStatement("SELECT response_text FROM responses WHERE email = ?");
                        ps.setString(1, email);
                        ResultSet rsResponse = ps.executeQuery();

                        String responseText = "";
                        if (rsResponse.next()) {
                            responseText = rsResponse.getString("response_text");
                        }
            %>
            <tr>
                <td><%= name %></td>
                <td><%= email %></td>
                <td><%= message %></td>
                <td>
                    <% if (!responseText.isEmpty()) { %>
                        <div class="response"><%= responseText %></div>
                    <% } else { %>
                        <i>No response yet</i>
                    <% } %>
                </td>
                <td>
                    <form method="post" action="manageMessages">
                        <input type="hidden" name="email" value="<%= email %>">
                        <textarea name="response" placeholder="Type your response here..." required></textarea>
                        <button type="submit" class="btn">Send Response</button>
                    </form>
                </td>
            </tr>
            <%
                        rsResponse.close();
                        ps.close();
                    }
                    rs.close();
                    st.close();
                    con.close();
                } catch (Exception e) {
                    out.println("Error: " + e.getMessage());
                }
            %>
        </table>
    </div>
</body>
</html>
