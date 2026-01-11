package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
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

    // Example credentials validation (replace with database validation)
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String loggedInUser = null;

    // Validate username and password
    if ("user".equals(username) && "password".equals(password)) {
        loggedInUser = username;
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Login - CareerVista</title>\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img27.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("        }\n");
      out.write("        .login-container {\n");
      out.write("            width: 100%;\n");
      out.write("            max-width: 400px;\n");
      out.write("            margin: 0 auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            background: rgba(255, 255, 255, 0.8);\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("            margin-top: 100px;\n");
      out.write("        }\n");
      out.write("        .login-container h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .input-field {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            margin: 10px 0;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("        }\n");
      out.write("        .btn {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            background-color: #007BFF;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("        .btn:hover {\n");
      out.write("            background-color: #0056b3;\n");
      out.write("        }\n");
      out.write("        .link {\n");
      out.write("            display: block;\n");
      out.write("            text-align: center;\n");
      out.write("            margin-top: 15px;\n");
      out.write("        }\n");
      out.write("        .link a {\n");
      out.write("            color: #007BFF;\n");
      out.write("            text-decoration: none;\n");
      out.write("        }\n");
      out.write("        .link a:hover {\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("    <div class=\"login-container\">\n");
      out.write("        <h2>Login to Job Portal</h2>\n");
      out.write("        ");

            if (loggedInUser != null) {
        
      out.write("\n");
      out.write("            <p>Welcome, ");
      out.print( loggedInUser );
      out.write("!</p>\n");
      out.write("            <form action=\"login.jsp\" method=\"POST\">\n");
      out.write("                <button type=\"submit\" class=\"btn\">Logout</button>\n");
      out.write("            </form>\n");
      out.write("        ");

            } else {
        
      out.write("\n");
      out.write("            <form action=\"login.jsp\" method=\"POST\">\n");
      out.write("                <input type=\"text\" name=\"username\" class=\"input-field\" placeholder=\"Username\" required>\n");
      out.write("                <input type=\"password\" name=\"password\" class=\"input-field\" placeholder=\"Password\" required>\n");
      out.write("                <button type=\"button\" class=\"btn\" onclick=\"location.href='loginhome.jsp';\">Login</button>\n");
      out.write("\n");
      out.write("                \n");
      out.write("            </form>\n");
      out.write("            <div class=\"link\">\n");
      out.write("                <p>Don't have an account? <a href=\"register.jsp\">Register here</a></p>\n");
      out.write("                <a href=\"home.jsp\">Back to home</a>\n");
      out.write("            </div>\n");
      out.write("        ");

            }
        
      out.write("\n");
      out.write("    </div>\n");
      out.write("\n");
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
