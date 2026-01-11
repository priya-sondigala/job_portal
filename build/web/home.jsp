<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Job Portal | Your Career Starts Here</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>

    <style>
        /* General Styling */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }
        body {
            height: 100vh;
            overflow: hidden;
            background-color: #f4f4f4;
        }

        /* Slideshow Background */
        .slideshow-container {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100vh;
            z-index: -1;
        }
        .slideshow-container img {
            position: absolute;
            width: 100%;
            height: 100%;
            object-fit: cover;
            opacity: 0;
            transition: opacity 1.5s ease-in-out;
        }
        .slideshow-container img.active {
            opacity: 1;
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
        .navbar .logo {
            font-size: 24px;
            font-weight: bold;
            letter-spacing: 1px;
        }
        .navbar .logo a {
            color: #f39c12;
            text-decoration: none;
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

        /* Hero Section */
        .hero {
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            text-align: center;
            background: rgba(0, 0, 0, 0.6);
            color: white;
            flex-direction: column;
            padding: 20px;
        }
        .hero h1 {
            font-size: 3.8rem;
            font-weight: bold;
            text-transform: uppercase;
        }
        .hero p {
            font-size: 1.5rem;
            margin: 20px 0;
        }
        .hero .btn-group {
            margin-top: 20px;
        }
        .hero a {
            display: inline-block;
            padding: 12px 25px;
            background: #f39c12;
            color: white;
            font-size: 18px;
            border-radius: 5px;
            text-decoration: none;
            transition: 0.3s;
            margin: 10px;
        }
        .hero a:hover {
            background: #e67e22;
            transform: scale(1.1);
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
        .social-icons {
            margin-top: 8px;
        }
        .social-icons a {
            color: #ddd;
            margin: 0 10px;
            font-size: 20px;
            transition: color 0.3s;
        }
        .social-icons a:hover {
            color: #f39c12;
        }
    </style>
    </style>
</head>
<body>
    <!-- Slideshow Background -->
    <div class="slideshow-container">
        <img src="img/img23.jpg" class="slide active">
        <img src="img/img20.jpg" class="slide">
        <img src="img/img26.jpg" class="slide">
    </div>

    <!-- Navbar -->
    <!-- Navbar -->
<div class="navbar">
    <div class="logo">
        <a href="home.jsp">
            <img src="img/logo.png" alt="CareerVista Logo" height="40" style="vertical-align: middle;">
            <span style="color: white;">Career</span><span style="color: #3498db">Vista</span>
        </a>
    </div>
    <div class="menu">
        <a href="home.jsp">Home</a>
        <a href="about.jsp">About</a>
        <a href="job.jsp">Jobs</a>
        <a href="contact.jsp">Contact</a>
        <a href="login.jsp">Login</a>
        <a href="adminlogin.jsp">Admin</a>
    </div>
</div>


    <!-- Hero Section -->
    <div class="hero">
        <h1>Find Your Dream Job</h1>
        <p>Connecting job seekers with top employers worldwide</p>
        <div class="btn-group">
            <a href="job.jsp">Explore Jobs</a>
            <a href="register.jsp">Sign Up Now</a>
        </div>
    </div>

    <!-- Footer -->
    <div class="footer">
        <div class="footer-content">
            <p>&copy; 2025 CareerVista. All rights reserved.</p>
        </div>
    </div>

    <!-- JavaScript for Slideshow -->
    <script>
        let slides = document.querySelectorAll('.slide');
        let index = 0;

        function changeSlide() {
            slides[index].classList.remove('active');
            index = (index + 1) % slides.length;
            slides[index].classList.add('active');
        }

        setInterval(changeSlide, 3000); // Change background every 3 seconds
    </script>
</body>
</html>
