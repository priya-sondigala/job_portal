package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class admin_005flogin_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Admin Login - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img6.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("        }\n");
      out.write("        .login-container {\n");
      out.write("            background: rgba(255, 255, 255, 0.9);\n");
      out.write("            margin: 100px auto;\n");
      out.write("            padding: 40px;\n");
      out.write("            max-width: 400px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("        }\n");
      out.write("        .login-container h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            font-size: 2rem;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .login-container input[type=\"text\"],\n");
      out.write("        .login-container input[type=\"password\"] {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px\n");
      out.write("                \n");
      out.write("                ;\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 5px;\n");
      out.write("        }\n");
      out.write("        .login-container input[type=\"submit\"] {\n");
      out.write("            background-color: #4CAF50;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            padding: 12px;\n");
      out.write("            font-size: 16px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            width: 100%;\n");
      out.write("        }\n");
      out.write("        .login-container input[type=\"submit\"]:hover {\n");
      out.write("            background-color: #45a049;\n");
      out.write("        }\n");
      out.write("        .error {\n");
      out.write("            color: red;\n");
      out.write("            font-size: 0.9rem;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        .footer {\n");
      out.write("            background-color: #f1f1f1;\n");
      out.write("            text-align: center;\n");
      out.write("            padding: 20px;\n");
      out.write("            margin-top: 50px;\n");
      out.write("            border-top: 1px solid #ddd;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("    <!-- Admin Login Form -->\n");
      out.write("    <div class=\"login-container\">\n");
      out.write("        <h2>Admin Login</h2>\n");
      out.write("        \n");
      out.write("        <!-- Error Message Display -->\n");
      out.write("        <div class=\"error\">\n");
      out.write("            ");
 
                String errorMessage = request.getParameter("error");
                if (errorMessage != null && !errorMessage.trim().isEmpty()) {
                    out.println(errorMessage);
                }
            
      out.write("\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Login Form -->\n");
      out.write("        <form action=\"admin.jsp\" method=\"GET\">\n");
      out.write("            <input type=\"text\" name=\"username\" placeholder=\"Admin Username\" required />\n");
      out.write("            <input type=\"password\" name=\"password\" placeholder=\"Admin Password\" required />\n");
      out.write("            <input type=\"submit\" value=\"Login\" />\n");
      out.write("        </form>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <div class=\"footer\">\n");
      out.write("        <p>&copy; 2024 Job Portal. All rights reserved.</p>\n");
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
