package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class register_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("    <title>Job Portal - Register</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("            background: url('img/img29.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            height: 100vh;\n");
      out.write("            margin: 0;\n");
      out.write("        }\n");
      out.write("        .container {\n");
      out.write("            width: 700px;\n");
      out.write("            background: rgba(255, 255, 255, 0.95);\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.3);\n");
      out.write("            display: flex;\n");
      out.write("            overflow: hidden;\n");
      out.write("        }\n");
      out.write("        .left-panel {\n");
      out.write("            background: #007bff;\n");
      out.write("            color: white;\n");
      out.write("            width: 35%;\n");
      out.write("            padding: 20px;\n");
      out.write("            text-align: center;\n");
      out.write("            display: flex;\n");
      out.write("            flex-direction: column;\n");
      out.write("            align-items: center;\n");
      out.write("            justify-content: center;\n");
      out.write("        }\n");
      out.write("        .logo {\n");
      out.write("            width: 100px;\n");
      out.write("            height: auto;\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("        }\n");
      out.write("        .right-panel {\n");
      out.write("            width: 65%;\n");
      out.write("            padding: 30px;\n");
      out.write("        }\n");
      out.write("        h2 {\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("            font-size: 26px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        label {\n");
      out.write("            display: block;\n");
      out.write("            font-weight: bold;\n");
      out.write("            margin: 10px 0 5px;\n");
      out.write("        }\n");
      out.write("        input, select, textarea {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            font-size: 14px;\n");
      out.write("        }\n");
      out.write("        input[type=\"submit\"] {\n");
      out.write("            background: #007bff;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            cursor: pointer;\n");
      out.write("            font-size: 16px;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 15px;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("        input[type=\"submit\"]:hover {\n");
      out.write("            background: #0056b3;\n");
      out.write("        }\n");
      out.write("        .error {\n");
      out.write("            color: red;\n");
      out.write("            font-size: 14px;\n");
      out.write("            margin-bottom: 10px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        p {\n");
      out.write("            margin-top: 15px;\n");
      out.write("            font-size: 14px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        a {\n");
      out.write("            color: #007bff;\n");
      out.write("            text-decoration: none;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        a:hover {\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <div class=\"left-panel\">\n");
      out.write("            <img src=\"img/logo.png\" alt=\"CareerVista Logo\" class=\"logo\" />\n");
      out.write("            <h2>Welcome to CareerVista</h2>\n");
      out.write("            <p>Your career starts here. Find your dream job now!</p>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"right-panel\">\n");
      out.write("            <h2>Register</h2>\n");
      out.write("            <form action=\"register\" method=\"POST\" enctype=\"multipart/form-data\">\n");
      out.write("                <div class=\"error\">\n");
      out.write("                    ");
 String errorMessage = request.getParameter("error");
                       if (errorMessage != null) { out.println(errorMessage); } 
      out.write("\n");
      out.write("                </div>\n");
      out.write("                <label for=\"fname\">Full Name</label>\n");
      out.write("                <input type=\"text\" id=\"fname\" name=\"fname\" required />\n");
      out.write("                <label for=\"username\">Username</label>\n");
      out.write("                <input type=\"text\" id=\"username\" name=\"username\" required />\n");
      out.write("                <label for=\"email\">Email</label>\n");
      out.write("                <input type=\"email\" id=\"email\" name=\"email\" required />\n");
      out.write("                <label for=\"password\">Password</label>\n");
      out.write("                <input type=\"password\" id=\"password\" name=\"password\" required />\n");
      out.write("                <label for=\"phone_number\">Phone Number</label>\n");
      out.write("                <input type=\"text\" id=\"phone_number\" name=\"phone_number\" pattern=\"\\d{10}\" title=\"Enter a valid 10-digit phone number\" required />\n");
      out.write("                <label for=\"gender\">Gender</label>\n");
      out.write("                <select id=\"gender\" name=\"gender\" required>\n");
      out.write("                    <option value=\"\" disabled selected>Choose Gender</option>\n");
      out.write("                    <option value=\"Male\">Male</option>\n");
      out.write("                    <option value=\"Female\">Female</option>\n");
      out.write("                    <option value=\"Other\">Other</option>\n");
      out.write("                </select>\n");
      out.write("                <label for=\"address\">Address (Optional)</label>\n");
      out.write("                <textarea id=\"address\" name=\"address\" rows=\"3\"></textarea>\n");
      out.write("                <input type=\"submit\" value=\"Register\" />\n");
      out.write("                <p>Already registered? <a href=\"login.jsp\">Login here</a></p>\n");
      out.write("                <p><a href=\"loginhome.jsp\">Back to home</a></p>\n");
      out.write("            </form>\n");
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
