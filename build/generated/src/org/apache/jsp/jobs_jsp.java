package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class jobs_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Jobs - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img7.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("        }\n");
      out.write("        /* Navbar Styling */\n");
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
      out.write("        /* Jobs Section */\n");
      out.write("        .jobs {\n");
      out.write("            padding: 50px 20px;\n");
      out.write("            background: rgba(255, 255, 255, 0.9);\n");
      out.write("            margin: 50px auto;\n");
      out.write("            max-width: 800px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("        }\n");
      out.write("        .jobs h1 {\n");
      out.write("            font-size: 2.5rem;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("            color: #333;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        .job-listing {\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            padding: 15px;\n");
      out.write("            margin: 15px 0;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            background: #fff;\n");
      out.write("        }\n");
      out.write("        .job-listing h3 {\n");
      out.write("            margin: 0;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .job-listing p {\n");
      out.write("            margin: 5px 0;\n");
      out.write("            color: #555;\n");
      out.write("        }\n");
      out.write("        .job-listing a {\n");
      out.write("            text-decoration: none;\n");
      out.write("            color: #007BFF;\n");
      out.write("        }\n");
      out.write("        .job-listing a:hover {\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("        /* Footer */\n");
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
      out.write("    <!-- Navbar -->\n");
      out.write("    <div class=\"navbar\">\n");
      out.write("        <div class=\"logo\">\n");
      out.write("            <a href=\"home.jsp\">Job Portal</a>\n");
      out.write("        </div>\n");
      out.write("        <div>\n");
      out.write("            <a href=\"home.jsp\">Home</a>\n");
      out.write("            <a href=\"about.jsp\">About</a>\n");
      out.write("            <a href=\"jobs.jsp\">Jobs</a>\n");
      out.write("            <a href=\"contact.jsp\">Contact</a>\n");
      out.write("            <a href=\"admin.jsp\">Admin</a> \n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Jobs Section -->\n");
      out.write("    <div class=\"jobs\">\n");
      out.write("        <h1>Available Jobs</h1>\n");
      out.write("        <!-- Example Job Listings -->\n");
      out.write("        <div class=\"job-listing\">\n");
      out.write("            <h3>Software Engineer</h3>\n");
      out.write("            <p>Location: San Francisco, CA</p>\n");
      out.write("            <p>Company: Tech Innovators</p>\n");
      out.write("            <a href=\"job_details.jsp?jobId=1\">View Details</a>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"job-listing\">\n");
      out.write("            <h3>Marketing Manager</h3>\n");
      out.write("            <p>Location: New York, NY</p>\n");
      out.write("            <p>Company: Creative Minds</p>\n");
      out.write("            <a href=\"job_details.jsp?jobId=2\">View Details</a>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"job-listing\">\n");
      out.write("            <h3>Data Analyst</h3>\n");
      out.write("            <p>Location: Remote</p>\n");
      out.write("            <p>Company: Data Insights Co.</p>\n");
      out.write("            <a href=\"job_details.jsp?jobId=3\">View Details</a>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <div class=\"footer\">\n");
      out.write("        <p>&copy; 2024 Job Portal. All rights reserved.</p>\n");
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
