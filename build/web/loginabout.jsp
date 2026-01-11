<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>About Us | CareerVista</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }
        body {
            background: url('img/img18.jpg') no-repeat center center fixed;
            background-size: cover;
        }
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
            transition: 0.3s;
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
        .about-section h1 {
            font-size: 2.5rem;
            color: #333;
            margin-bottom: 20px;
        }
        .about-section p {
            font-size: 1.2rem;
            color: #666;
            line-height: 1.8;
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
            <a href="loginhome.jsp">Home</a>
            <a href="loginabout.jsp">About</a>
            <a href="loginjob.jsp">Jobs</a>
            <a href="logincontact.jsp">Contact</a>
            
        </div>
    </div>
    <div class="about-section">
        <h1>About CareerVista</h1>
        <p>CareerVista is a leading job portal designed to connect job seekers with top employers worldwide. Our mission is to make job hunting easy, efficient, and rewarding. Whether you are a fresh graduate or an experienced professional, we provide the right platform to explore endless career opportunities.</p>
        <p>We partner with top organizations and recruiters to bring you the best job listings, career resources, and networking opportunities. Join us today and take the next step towards your dream job!</p>
    </div>
    <!-- Footer -->
    <div class="footer">
        <p>&copy; 2025 CareerVista. All rights reserved.</p>
        
    </div>
</body>
</html>
