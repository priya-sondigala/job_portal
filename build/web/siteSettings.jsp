<!DOCTYPE html>
<html>
<head>
    <title>Site Settings</title>
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(45deg, #e3f2fd, #90caf9);
            margin: 0;
            padding: 0;
        }
        .nav {
            background: linear-gradient(90deg, #1e3c72, #2a5298);
            color: white;
            padding: 25px 0;
            text-align: center;
            font-size: 18px;
        }
        .nav a {
            color: white;
            text-decoration: none;
            margin: 0 20px;
            font-weight: bold;
        }
        .container {
            max-width: 800px;
            margin: 30px auto;
            padding: 20px;
            background: white;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
            border-radius: 12px;
        }
        .container h2 {
            text-align: center;
            color: #333;
        }
        .form-group {
            margin-bottom: 20px;
        }
        .form-group label {
            font-weight: bold;
        }
        .form-group input, .form-group select {
            width: 100%;
            padding: 10px;
            border-radius: 6px;
            border: 1px solid #ccc;
        }
        .btn {
            background: #1e3c72;
            color: white;
            padding: 10px 15px;
            border: none;
            cursor: pointer;
            border-radius: 6px;
            width: 100%;
            font-size: 16px;
        }
        .btn:hover {
            background: #2a5298;
        }
    </style>
</head>
<body>
    <div class="nav">
        <h1>Admin Dashboard</h1>
        <a href="adminDashboard.jsp">Home</a>
        <a href="mangejobs.jsp">Manage Jobs</a>
        <a href="manageUser.jsp">Manage Users</a>
        <a href="manageMessages.jsp">Manage Messages</a>
        <a href="siteSettings.jsp">Site Settings</a>
        <a href="adminlogout.jsp">Logout</a>
    </div>
    <div class="container">
        <h2>Site Settings</h2>
        <form action="updateSettings.jsp" method="post">
            <div class="form-group">
                <label>Site Title:</label>
                <input type="text" name="siteTitle" placeholder="Enter site title" required>
            </div>
            <div class="form-group">
                <label>Contact Email:</label>
                <input type="email" name="contactEmail" placeholder="Enter contact email" required>
            </div>
            <div class="form-group">
                <label>Allow Job Posting:</label>
                <select name="allowPosting">
                    <option value="yes">Yes</option>
                    <option value="no">No</option>
                </select>
            </div>
            <button type="submit" class="btn">Save Settings</button>
        </form>
    </div>
</body>
</html>
