package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import javax.servlet.http.*;
import javax.servlet.*;

public final class contact_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html; charset=UTF-8");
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
      out.write('\n');

    // Check if the user is logged in
    String loggedInUser = (String) session.getAttribute("userEmail");

    if (loggedInUser == null) {
        // Redirect to login page if not logged in
        response.sendRedirect("login.jsp");
        return;
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Contact Us - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        * {\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            box-sizing: border-box;\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("        }\n");
      out.write("        body {\n");
      out.write("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img11.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("            color: #333;\n");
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
      out.write("        .navbar .logo a, .navbar a {\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            font-size: 17px;\n");
      out.write("            margin: 0 15px;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("        .navbar .logo a {\n");
      out.write("            font-size: 22px;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        .navbar a:hover {\n");
      out.write("            color: #f39c12;\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("        .navbar div {\n");
      out.write("            display: flex;\n");
      out.write("            flex-wrap: nowrap;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Contact Section */\n");
      out.write("        .contact {\n");
      out.write("            padding: 70px 20px;\n");
      out.write("            background: rgba(255, 255, 255, 0.8);\n");
      out.write("            margin: 80px auto;\n");
      out.write("            max-width: 900px;\n");
      out.write("            border-radius: 15px;\n");
      out.write("            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        .contact h1 {\n");
      out.write("            font-size: 2.8rem;\n");
      out.write("            color: #1e1e1e;\n");
      out.write("            margin-bottom: 40px;\n");
      out.write("            font-weight: 600;\n");
      out.write("        }\n");
      out.write("        .contact-form {\n");
      out.write("            display: flex;\n");
      out.write("            flex-direction: column;\n");
      out.write("            gap: 25px;\n");
      out.write("        }\n");
      out.write("        .contact-form label {\n");
      out.write("            font-size: 1.2rem;\n");
      out.write("            color: #555;\n");
      out.write("            font-weight: 500;\n");
      out.write("            text-align: left;\n");
      out.write("        }\n");
      out.write("        .contact-form input,\n");
      out.write("        .contact-form textarea {\n");
      out.write("            padding: 15px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            font-size: 1rem;\n");
      out.write("            width: 100%;\n");
      out.write("            box-sizing: border-box;\n");
      out.write("            transition: border-color 0.3s ease;\n");
      out.write("        }\n");
      out.write("        .contact-form input:focus,\n");
      out.write("        .contact-form textarea:focus {\n");
      out.write("            border-color: #007BFF;\n");
      out.write("            outline: none;\n");
      out.write("        }\n");
      out.write("        .contact-form textarea {\n");
      out.write("            resize: none;\n");
      out.write("            min-height: 150px;\n");
      out.write("        }\n");
      out.write("        .contact-form button {\n");
      out.write("            padding: 12px 25px;\n");
      out.write("            background-color: #007BFF;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            font-size: 1.1rem;\n");
      out.write("            cursor: pointer;\n");
      out.write("            transition: background-color 0.3s ease;\n");
      out.write("        }\n");
      out.write("        .contact-form button:hover {\n");
      out.write("            background-color: #0056b3;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Footer */\n");
      out.write("        .footer {\n");
      out.write("            background: rgba(0, 0, 0, 0.85);\n");
      out.write("            color: white;\n");
      out.write("            text-align: center;\n");
      out.write("            padding: 15px;\n");
      out.write("            margin-top: 50px;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <!-- Navbar -->\n");
      out.write("    <div class=\"navbar\">\n");
      out.write("        <div class=\"logo\">\n");
      out.write("            <img src=\"img/logo.png\" alt=\"CareerVista Logo\" height=\"40\" style=\"vertical-align: middle;\">\n");
      out.write("            <span style=\"color: white;\">Career</span><span style=\"color: #3498db\">Vista</span>\n");
      out.write("        </div>\n");
      out.write("        <div>\n");
      out.write("            <a href=\"home.jsp\">Home</a>\n");
      out.write("            <a href=\"about.jsp\">About</a>\n");
      out.write("            <a href=\"job.jsp\">Jobs</a>\n");
      out.write("            <a href=\"contact.jsp\">Contact</a>\n");
      out.write("            ");
 if (loggedInUser != null) { 
      out.write("\n");
      out.write("                <a href=\"logout.jsp\">Logout</a>\n");
      out.write("            ");
 } else { 
      out.write("\n");
      out.write("                <a href=\"login.jsp\">Login</a>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Contact Section -->\n");
      out.write("    <div class=\"contact\">\n");
      out.write("        <h1>Contact Us</h1>\n");
      out.write("        <form class=\"contact-form\" action=\"contact\" method=\"post\">\n");
      out.write("            <label for=\"name\">Your Name</label>\n");
      out.write("            <input type=\"text\" id=\"name\" name=\"name\" placeholder=\"Enter your name\" required>\n");
      out.write("\n");
      out.write("            <label for=\"email\">Your Email</label>\n");
      out.write("            <input type=\"email\" id=\"email\" name=\"email\" value=\"");
      out.print( loggedInUser );
      out.write("\" readonly required>\n");
      out.write("\n");
      out.write("            <label for=\"message\">Your Message</label>\n");
      out.write("            <textarea id=\"message\" name=\"message\" placeholder=\"Write your message here\" required></textarea>\n");
      out.write("\n");
      out.write("            <button type=\"submit\">Send Message</button>\n");
      out.write("        </form>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <div class=\"footer\">\n");
      out.write("        <p>&copy; 2025 CareerVista. All rights reserved.</p>\n");
      out.write("    </div>\n");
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
