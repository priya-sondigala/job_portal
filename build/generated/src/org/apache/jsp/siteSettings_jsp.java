package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class siteSettings_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Site Settings</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("            background: linear-gradient(45deg, #e3f2fd, #90caf9);\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("        }\n");
      out.write("        .nav {\n");
      out.write("            background: linear-gradient(90deg, #1e3c72, #2a5298);\n");
      out.write("            color: white;\n");
      out.write("            padding: 25px 0;\n");
      out.write("            text-align: center;\n");
      out.write("            font-size: 18px;\n");
      out.write("        }\n");
      out.write("        .nav a {\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            margin: 0 20px;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        .container {\n");
      out.write("            max-width: 800px;\n");
      out.write("            margin: 30px auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            background: white;\n");
      out.write("            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);\n");
      out.write("            border-radius: 12px;\n");
      out.write("        }\n");
      out.write("        .container h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .form-group {\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .form-group label {\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        .form-group input, .form-group select {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("        }\n");
      out.write("        .btn {\n");
      out.write("            background: #1e3c72;\n");
      out.write("            color: white;\n");
      out.write("            padding: 10px 15px;\n");
      out.write("            border: none;\n");
      out.write("            cursor: pointer;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            width: 100%;\n");
      out.write("            font-size: 16px;\n");
      out.write("        }\n");
      out.write("        .btn:hover {\n");
      out.write("            background: #2a5298;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"nav\">\n");
      out.write("        <h1>Admin Dashboard</h1>\n");
      out.write("        <a href=\"adminDashboard.jsp\">Home</a>\n");
      out.write("        <a href=\"mangejobs.jsp\">Manage Jobs</a>\n");
      out.write("        <a href=\"manageUser.jsp\">Manage Users</a>\n");
      out.write("        <a href=\"manageMessages.jsp\">Manage Messages</a>\n");
      out.write("        <a href=\"siteSettings.jsp\">Site Settings</a>\n");
      out.write("        <a href=\"adminlogout.jsp\">Logout</a>\n");
      out.write("    </div>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h2>Site Settings</h2>\n");
      out.write("        <form action=\"updateSettings.jsp\" method=\"post\">\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label>Site Title:</label>\n");
      out.write("                <input type=\"text\" name=\"siteTitle\" placeholder=\"Enter site title\" required>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label>Contact Email:</label>\n");
      out.write("                <input type=\"email\" name=\"contactEmail\" placeholder=\"Enter contact email\" required>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label>Allow Job Posting:</label>\n");
      out.write("                <select name=\"allowPosting\">\n");
      out.write("                    <option value=\"yes\">Yes</option>\n");
      out.write("                    <option value=\"no\">No</option>\n");
      out.write("                </select>\n");
      out.write("            </div>\n");
      out.write("            <button type=\"submit\" class=\"btn\">Save Settings</button>\n");
      out.write("        </form>\n");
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
