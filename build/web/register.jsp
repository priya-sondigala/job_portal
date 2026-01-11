<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Job Portal - Register</title>
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: url('img/img29.jpg') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .container {
            width: 700px;
            background: rgba(255, 255, 255, 0.95);
            border-radius: 10px;
            box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.3);
            display: flex;
            overflow: hidden;
        }
        .left-panel {
            background: #007bff;
            color: white;
            width: 35%;
            padding: 20px;
            text-align: center;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
        }
        .logo {
            width: 100px;
            height: auto;
            margin-bottom: 15px;
        }
        .right-panel {
            width: 65%;
            padding: 30px;
        }
        h2 {
            margin-bottom: 20px;
            font-size: 26px;
            text-align: center;
        }
        label {
            display: block;
            font-weight: bold;
            margin: 10px 0 5px;
        }
        input, select, textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }
        input[type="submit"] {
            background: #007bff;
            color: white;
            border: none;
            cursor: pointer;
            font-size: 16px;
            padding: 12px;
            margin-top: 15px;
            transition: 0.3s;
        }
        input[type="submit"]:hover {
            background: #0056b3;
        }
        .error {
            color: red;
            font-size: 14px;
            margin-bottom: 10px;
            text-align: center;
        }
        p {
            margin-top: 15px;
            font-size: 14px;
            text-align: center;
        }
        a {
            color: #007bff;
            text-decoration: none;
            font-weight: bold;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="left-panel">
            <img src="img/logo.png" alt="CareerVista Logo" class="logo" />
            <h2>Welcome to CareerVista</h2>
            <p>Your career starts here. Find your dream job now!</p>
        </div>
        <div class="right-panel">
            <h2>Register</h2>
            <form action="register" method="POST" enctype="multipart/form-data">
                <div class="error">
                    <% String errorMessage = request.getParameter("error");
                       if (errorMessage != null) { out.println(errorMessage); } %>
                </div>
                <label for="fname">Full Name</label>
                <input type="text" id="fname" name="fname" required />
                <label for="username">Username</label>
                <input type="text" id="username" name="username" required />
                <label for="email">Email</label>
                <input type="email" id="email" name="email" required />
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required />
                <label for="phone_number">Phone Number</label>
                <input type="text" id="phone_number" name="phone_number" pattern="\d{10}" title="Enter a valid 10-digit phone number" required />
                <label for="gender">Gender</label>
                <select id="gender" name="gender" required>
                    <option value="" disabled selected>Choose Gender</option>
                    <option value="Male">Male</option>
                    <option value="Female">Female</option>
                    <option value="Other">Other</option>
                </select>
                <label for="address">Address (Optional)</label>
                <textarea id="address" name="address" rows="3"></textarea>
                <input type="submit" value="Register" />
                <p>Already registered? <a href="login.jsp">Login here</a></p>
                <p><a href="loginhome.jsp">Back to home</a></p>
            </form>
        </div>
    </div>
</body>
</html>
