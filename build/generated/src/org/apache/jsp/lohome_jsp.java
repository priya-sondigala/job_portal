package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class lohome_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write('\n');

    String userName = (String) session.getAttribute("userName");
    boolean isLoggedIn = (userName != null);

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Job Portal | Your Career Starts Here</title>\n");
      out.write("    <link href=\"https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap\" rel=\"stylesheet\">\n");
      out.write("    <script src=\"https://kit.fontawesome.com/a076d05399.js\" crossorigin=\"anonymous\"></script>\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        * {\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            box-sizing: border-box;\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("        }\n");
      out.write("        body {\n");
      out.write("            height: 100vh;\n");
      out.write("            overflow: hidden;\n");
      out.write("            background-color: #f4f4f4;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Slideshow Background */\n");
      out.write("        .slideshow-container {\n");
      out.write("            position: fixed;\n");
      out.write("            top: 0;\n");
      out.write("            left: 0;\n");
      out.write("            width: 100%;\n");
      out.write("            height: 100vh;\n");
      out.write("            z-index: -1;\n");
      out.write("        }\n");
      out.write("        .slideshow-container img {\n");
      out.write("            position: absolute;\n");
      out.write("            width: 100%;\n");
      out.write("            height: 100%;\n");
      out.write("            object-fit: cover;\n");
      out.write("            opacity: 0;\n");
      out.write("            transition: opacity 1.5s ease-in-out;\n");
      out.write("        }\n");
      out.write("        .slideshow-container img.active {\n");
      out.write("            opacity: 1;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Navbar Styling */\n");
      out.write("        .navbar {\n");
      out.write("            background-color: rgba(0, 0, 0, 0.85);\n");
      out.write("            color: white;\n");
      out.write("            padding: 15px 30px;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: space-between;\n");
      out.write("            align-items: center;\n");
      out.write("            width: 100%;\n");
      out.write("            position: fixed;\n");
      out.write("            top: 0;\n");
      out.write("            z-index: 1000;\n");
      out.write("            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);\n");
      out.write("        }\n");
      out.write("        .navbar .logo {\n");
      out.write("            font-size: 24px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            letter-spacing: 1px;\n");
      out.write("        }\n");
      out.write("        .navbar .logo a {\n");
      out.write("            color: #f39c12;\n");
      out.write("            text-decoration: none;\n");
      out.write("        }\n");
      out.write("        .navbar .menu a {\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            font-size: 16px;\n");
      out.write("            margin: 0 15px;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("        .navbar .menu a:hover {\n");
      out.write("            color: #f39c12;\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Hero Section */\n");
      out.write("        .hero {\n");
      out.write("            height: 100vh;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            text-align: center;\n");
      out.write("            background: rgba(0, 0, 0, 0.6);\n");
      out.write("            color: white;\n");
      out.write("            flex-direction: column;\n");
      out.write("            padding: 20px;\n");
      out.write("        }\n");
      out.write("        .hero h1 {\n");
      out.write("            font-size: 3.8rem;\n");
      out.write("            font-weight: bold;\n");
      out.write("            text-transform: uppercase;\n");
      out.write("        }\n");
      out.write("        .hero p {\n");
      out.write("            font-size: 1.5rem;\n");
      out.write("            margin: 20px 0;\n");
      out.write("        }\n");
      out.write("        .hero .btn-group {\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("        .hero a {\n");
      out.write("            display: inline-block;\n");
      out.write("            padding: 12px 25px;\n");
      out.write("            background: #f39c12;\n");
      out.write("            color: white;\n");
      out.write("            font-size: 18px;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            text-decoration: none;\n");
      out.write("            transition: 0.3s;\n");
      out.write("            margin: 10px;\n");
      out.write("        }\n");
      out.write("        .hero a:hover {\n");
      out.write("            background: #e67e22;\n");
      out.write("            transform: scale(1.1);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Footer */\n");
      out.write("        .footer {\n");
      out.write("            background: rgba(0, 0, 0, 0.85);\n");
      out.write("            color: white;\n");
      out.write("            text-align: center;\n");
      out.write("            padding: 10px;\n");
      out.write("            position: fixed;\n");
      out.write("            bottom: 0;\n");
      out.write("            width: 100%;\n");
      out.write("        }\n");
      out.write("        .footer .social-icons {\n");
      out.write("            margin-top: 10px;\n");
      out.write("        }\n");
      out.write("        .footer .social-icons a {\n");
      out.write("            color: white;\n");
      out.write("            margin: 0 10px;\n");
      out.write("            font-size: 20px;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("        .footer .social-icons a:hover {\n");
      out.write("            color: #f39c12;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <!-- Slideshow Background -->\n");
      out.write("    <div class=\"slideshow-container\">\n");
      out.write("        <img src=\"img/img23.jpg\" class=\"slide active\">\n");
      out.write("        <img src=\"img/img20.jpg\" class=\"slide\">\n");
      out.write("        <img src=\"img/img26.jpg\" class=\"slide\">\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Navbar -->\n");
      out.write("    <div class=\"navbar\">\n");
      out.write("        <div class=\"logo\">\n");
      out.write("            <a href=\"home.jsp\">CareerVista</a>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"menu\">\n");
      out.write("            <a href=\"home.jsp\">Home</a>\n");
      out.write("            <a href=\"about.jsp\">About</a>\n");
      out.write("            <a href=\"job.jsp\">Jobs</a>\n");
      out.write("            <a href=\"contact.jsp\">Contact</a>\n");
      out.write("            \n");
      out.write("\n");
      out.write("            ");
 if (isLoggedIn) { 
      out.write("\n");
      out.write("                <a href=\"profile.jsp\">");
      out.print( userName );
      out.write("</a>\n");
      out.write("                <a href=\"logout.jsp\">Log Out</a>\n");
      out.write("            ");
 } else { 
      out.write("\n");
      out.write("                \n");
      out.write("                <a href=\"login.jsp\">Login</a>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Hero Section -->\n");
      out.write("    <div class=\"hero\">\n");
      out.write("        <h1>Find Your Dream Job</h1>\n");
      out.write("        <p>Connecting job seekers with top employers worldwide</p>\n");
      out.write("        <div class=\"btn-group\">\n");
      out.write("            ");
 if (isLoggedIn) { 
      out.write("\n");
      out.write("                <a href=\"loginhome.jsp\">Go to Dashboard</a>\n");
      out.write("            ");
 } else { 
      out.write("\n");
      out.write("                <a href=\"job.jsp\">Explore Jobs</a>\n");
      out.write("                <a href=\"register.jsp\">Sign Up Now</a>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <div class=\"footer\">\n");
      out.write("        <p>&copy; 2025 Job Portal. All rights reserved.</p>\n");
      out.write("        <div class=\"social-icons\">\n");
      out.write("            <a href=\"#\"><i class=\"fab fa-facebook\"></i></a>\n");
      out.write("            <a href=\"#\"><i class=\"fab fa-twitter\"></i></a>\n");
      out.write("            <a href=\"#\"><i class=\"fab fa-linkedin\"></i></a>\n");
      out.write("            <a href=\"#\"><i class=\"fab fa-instagram\"></i></a>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- JavaScript for Slideshow -->\n");
      out.write("    <script>\n");
      out.write("        let slides = document.querySelectorAll('.slide');\n");
      out.write("        let index = 0;\n");
      out.write("\n");
      out.write("        function changeSlide() {\n");
      out.write("            slides[index].classList.remove('active');\n");
      out.write("            index = (index + 1) % slides.length;\n");
      out.write("            slides[index].classList.add('active');\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        setInterval(changeSlide, 3000); // Change background every 4 seconds\n");
      out.write("    </script>\n");
      out.write("</body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
