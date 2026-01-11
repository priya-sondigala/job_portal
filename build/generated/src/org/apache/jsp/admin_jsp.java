package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class admin_jsp extends org.apache.jasper.runtime.HttpJspBase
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

    // Hardcoded admin credentials
    String adminUsername = "admin";
    String adminPassword = "admin123";

    // Retrieve input values
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    if (username != null && password != null) {
        if (username.equals(adminUsername) && password.equals(adminPassword)) {
            // Admin authenticated
            session.setAttribute("isAdmin", true); // Set session attribute for admin
            response.sendRedirect("admin.jsp"); // Redirect to admin dashboard
        } else {
            // Authentication failed
            response.sendRedirect("admin_login.jsp?error=Invalid Username or Password");
        }
    } else {
        response.sendRedirect("admin_login.jsp?error=Please enter Username and Password");
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Admin Panel - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img2.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("        }\n");
      out.write("        .navbar {\n");
      out.write("            background-color: #333;\n");
      out.write("            color: white;\n");
      out.write("            padding: 10px 20px;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: space-between;\n");
      out.write("            align-items: center;\n");
      out.write("            position: sticky;\n");
      out.write("            top: 0;\n");
      out.write("            z-index: 1000;\n");
      out.write("        }\n");
      out.write("        .navbar a {\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            margin: 0 15px;\n");
      out.write("        }\n");
      out.write("        .navbar a:hover {\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("        .admin-panel {\n");
      out.write("            padding: 50px 20px;\n");
      out.write("            margin: 50px auto;\n");
      out.write("            max-width: 900px;\n");
      out.write("            background: rgba(255, 255, 255, 0.9);\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("        }\n");
      out.write("        .admin-panel h1 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .admin-actions {\n");
      out.write("            display: flex;\n");
      out.write("            flex-wrap: wrap;\n");
      out.write("            justify-content: space-around;\n");
      out.write("            margin-top: 30px;\n");
      out.write("        }\n");
      out.write("        .action-card {\n");
      out.write("            width: 250px;\n");
      out.write("            text-align: center;\n");
      out.write("            padding: 20px;\n");
      out.write("            margin: 15px;\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            background: #fff;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("            transition: transform 0.2s;\n");
      out.write("        }\n");
      out.write("        .action-card:hover {\n");
      out.write("            transform: scale(1.05);\n");
      out.write("        }\n");
      out.write("        .action-card h3 {\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .action-card a {\n");
      out.write("            text-decoration: none;\n");
      out.write("            color: #007BFF;\n");
      out.write("        }\n");
      out.write("        .action-card a:hover {\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <!-- Navbar -->\n");
      out.write("    <div class=\"navbar\">\n");
      out.write("        <div class=\"logo\">\n");
      out.write("            <a href=\"admin.jsp\">Admin Panel</a>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"links\">\n");
      out.write("            <a href=\"logout.jsp\">Logout</a>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Admin Panel -->\n");
      out.write("    <div class=\"admin-panel\">\n");
      out.write("        <h1>Admin Panel</h1>\n");
      out.write("        <div class=\"admin-actions\">\n");
      out.write("            <div class=\"action-card\">\n");
      out.write("                <h3>Manage Jobs</h3>\n");
      out.write("                <a href=\"manage-jobs.jsp\">View/Edit/Delete Jobs</a>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"action-card\">\n");
      out.write("                <h3>Manage Users</h3>\n");
      out.write("                <a href=\"manage-users.jsp\">View/Edit/Delete Users</a>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"action-card\">\n");
      out.write("                <h3>View Messages</h3>\n");
      out.write("                <a href=\"view-messages.jsp\">Contact Form Submissions</a>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"action-card\">\n");
      out.write("                <h3>Site Analytics</h3>\n");
      out.write("                <a href=\"analytics.jsp\">View Analytics</a>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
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
