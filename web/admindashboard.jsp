<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(45deg, #e3f2fd, #90caf9);
            margin: 0;
            padding: 0;
        }

        /* Navigation Bar */
        .nav {
            background: linear-gradient(90deg, #1e3c72, #2a5298);
            color: white;
            padding: 25px 0;
            text-align: center;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.3);
            font-size: 18px;
        }
        .nav h1 {
            margin: 0;
            font-size: 28px;
        }
        .nav a {
            color: white;
            text-decoration: none;
            margin: 0 20px;
            font-weight: bold;
            transition: color 0.3s;
        }
        .nav a:hover {
            color: #ffeb3b;
        }

        /* Container */
        .container {
            max-width: 1200px;
            margin: 30px auto;
            padding: 20px;
            background: white;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
            border-radius: 12px;
            text-align: center;
        }

        /* Header */
        .header h2 {
            color: #333;
            font-size: 32px;
        }
        .header p {
            font-size: 18px;
            color: #666;
        }

        /* Grid Layout */
        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
            gap: 20px;
            margin-top: 30px;
        }

        /* Cards */
        .card {
            padding: 25px;
            text-align: center;
            border-radius: 12px;
            background: linear-gradient(135deg, #1e3c72, #2a5298);
            color: white;
            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
            transition: transform 0.3s, box-shadow 0.3s;
        }
        .card:nth-child(2) { background: linear-gradient(135deg, #009688, #4db6ac); }
        .card:nth-child(3) { background: linear-gradient(135deg, #ff7043, #ff5722); }
        .card:nth-child(4) { background: linear-gradient(135deg, #7b1fa2, #9c27b0); }
        
        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0px 8px 15px rgba(0, 0, 0, 0.3);
        }
        .card h3 {
            margin-bottom: 15px;
            font-size: 24px;
        }
        .card p {
            font-size: 16px;
            margin-bottom: 20px;
        }
        .card a {
            text-decoration: none;
            background: white;
            color: #333;
            padding: 12px 18px;
            border-radius: 6px;
            font-weight: bold;
            transition: background 0.3s, color 0.3s;
        }
        .card a:hover {
            background: #ffeb3b;
            color: #000;
        }
    </style>
</head>
<body>
    <div class="nav">
        <h1>Admin Dashboard</h1><br>
        <a href="admindashboard.jsp">Home</a>
        <a href="mangejobs.jsp">Manage Jobs</a>
        <a href="manageUser.jsp">Manage Users</a>
        <a href="manageMessages.jsp">Manage Messages</a>
        <a href="manageapplication.jsp">Manage Applications</a>
        <a href="adminlogout.jsp">Logout</a>
    </div>
    <div class="container">
        <div class="header">
            <h2>Welcome, Admin!</h2>
            <p>Manage all the core functionalities of the job portal efficiently.</p>
        </div>
        <div class="grid">
            <div class="card">
                <h3>Manage Jobs</h3>
                <p>View, add, edit, or delete job postings.</p>
                <a href="mangejobs.jsp">Go to Jobs</a>
            </div>
            <div class="card">
                <h3>Manage Users</h3>
                <p>View, delete, or manage registered users.</p>
                <a href="manageUser.jsp">Go to Users</a>
            </div>
            <div class="card">
                <h3>Manage Messages</h3>
                <p>View and respond to user messages.</p>
                <a href="manageMessages.jsp">Go to Messages</a>
            </div>
            <div class="card">
                <h3>Manage Application</h3>
                <p>View and respond to the applications.</p>
                <a href="manageapplication.jsp">Go to Applications</a>
            </div>
        </div>
    </div>
</body>
</html>
