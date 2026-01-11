package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class admindashboard_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Admin Dashboard</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("            background: linear-gradient(45deg, #e3f2fd, #90caf9);\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Navigation Bar */\n");
      out.write("        .nav {\n");
      out.write("            background: linear-gradient(90deg, #1e3c72, #2a5298);\n");
      out.write("            color: white;\n");
      out.write("            padding: 25px 0;\n");
      out.write("            text-align: center;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.3);\n");
      out.write("            font-size: 18px;\n");
      out.write("        }\n");
      out.write("        .nav h1 {\n");
      out.write("            margin: 0;\n");
      out.write("            font-size: 28px;\n");
      out.write("        }\n");
      out.write("        .nav a {\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            margin: 0 20px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            transition: color 0.3s;\n");
      out.write("        }\n");
      out.write("        .nav a:hover {\n");
      out.write("            color: #ffeb3b;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Container */\n");
      out.write("        .container {\n");
      out.write("            max-width: 1200px;\n");
      out.write("            margin: 30px auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            background: white;\n");
      out.write("            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);\n");
      out.write("            border-radius: 12px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Header */\n");
      out.write("        .header h2 {\n");
      out.write("            color: #333;\n");
      out.write("            font-size: 32px;\n");
      out.write("        }\n");
      out.write("        .header p {\n");
      out.write("            font-size: 18px;\n");
      out.write("            color: #666;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Grid Layout */\n");
      out.write("        .grid {\n");
      out.write("            display: grid;\n");
      out.write("            grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));\n");
      out.write("            gap: 20px;\n");
      out.write("            margin-top: 30px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Cards */\n");
      out.write("        .card {\n");
      out.write("            padding: 25px;\n");
      out.write("            text-align: center;\n");
      out.write("            border-radius: 12px;\n");
      out.write("            background: linear-gradient(135deg, #1e3c72, #2a5298);\n");
      out.write("            color: white;\n");
      out.write("            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);\n");
      out.write("            transition: transform 0.3s, box-shadow 0.3s;\n");
      out.write("        }\n");
      out.write("        .card:nth-child(2) { background: linear-gradient(135deg, #009688, #4db6ac); }\n");
      out.write("        .card:nth-child(3) { background: linear-gradient(135deg, #ff7043, #ff5722); }\n");
      out.write("        .card:nth-child(4) { background: linear-gradient(135deg, #7b1fa2, #9c27b0); }\n");
      out.write("        \n");
      out.write("        .card:hover {\n");
      out.write("            transform: translateY(-5px);\n");
      out.write("            box-shadow: 0px 8px 15px rgba(0, 0, 0, 0.3);\n");
      out.write("        }\n");
      out.write("        .card h3 {\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("            font-size: 24px;\n");
      out.write("        }\n");
      out.write("        .card p {\n");
      out.write("            font-size: 16px;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .card a {\n");
      out.write("            text-decoration: none;\n");
      out.write("            background: white;\n");
      out.write("            color: #333;\n");
      out.write("            padding: 12px 18px;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            transition: background 0.3s, color 0.3s;\n");
      out.write("        }\n");
      out.write("        .card a:hover {\n");
      out.write("            background: #ffeb3b;\n");
      out.write("            color: #000;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"nav\">\n");
      out.write("        <h1>Admin Dashboard</h1><br>\n");
      out.write("        <a href=\"admindashboard.jsp\">Home</a>\n");
      out.write("        <a href=\"mangejobs.jsp\">Manage Jobs</a>\n");
      out.write("        <a href=\"manageUser.jsp\">Manage Users</a>\n");
      out.write("        <a href=\"manageMessages.jsp\">Manage Messages</a>\n");
      out.write("        <a href=\"manageapplication.jsp\">Manage Applications</a>\n");
      out.write("        <a href=\"adminlogout.jsp\">Logout</a>\n");
      out.write("    </div>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <div class=\"header\">\n");
      out.write("            <h2>Welcome, Admin!</h2>\n");
      out.write("            <p>Manage all the core functionalities of the job portal efficiently.</p>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"grid\">\n");
      out.write("            <div class=\"card\">\n");
      out.write("                <h3>Manage Jobs</h3>\n");
      out.write("                <p>View, add, edit, or delete job postings.</p>\n");
      out.write("                <a href=\"mangejobs.jsp\">Go to Jobs</a>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"card\">\n");
      out.write("                <h3>Manage Users</h3>\n");
      out.write("                <p>View, delete, or manage registered users.</p>\n");
      out.write("                <a href=\"manageUser.jsp\">Go to Users</a>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"card\">\n");
      out.write("                <h3>Manage Messages</h3>\n");
      out.write("                <p>View and respond to user messages.</p>\n");
      out.write("                <a href=\"manageMessages.jsp\">Go to Messages</a>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"card\">\n");
      out.write("                <h3>Manage Application</h3>\n");
      out.write("                <p>View and respond to the applications.</p>\n");
      out.write("                <a href=\"manageapplication.jsp\">Go to Applications</a>\n");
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
