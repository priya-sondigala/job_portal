package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class job_005fdetails_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Job Details - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        /* General Styling */\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img7.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("        }\n");
      out.write("        /* Details Section */\n");
      out.write("        .details {\n");
      out.write("            padding: 50px 20px;\n");
      out.write("            background: rgba(255, 255, 255, 0.9);\n");
      out.write("            margin: 50px auto;\n");
      out.write("            max-width: 800px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("        }\n");
      out.write("        h1 {\n");
      out.write("            text-align: center;\n");
      out.write("            font-size: 2.5rem;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .job-details {\n");
      out.write("            padding: 20px;\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            background: #fff;\n");
      out.write("        }\n");
      out.write("        .job-details h3 {\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .job-details p {\n");
      out.write("            color: #555;\n");
      out.write("            margin: 10px 0;\n");
      out.write("        }\n");
      out.write("        .action-button {\n");
      out.write("            display: inline-block;\n");
      out.write("            margin-top: 20px;\n");
      out.write("            padding: 10px 15px;\n");
      out.write("            text-decoration: none;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            color: white;\n");
      out.write("            background-color: #28a745;\n");
      out.write("        }\n");
      out.write("        .action-button:hover {\n");
      out.write("            background-color: #218838;\n");
      out.write("        }\n");
      out.write("         /* Footer */\n");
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
      out.write("        .back-button {\n");
      out.write("            display: inline-block;\n");
      out.write("            margin-top: 20px;\n");
      out.write("            padding: 10px 15px;\n");
      out.write("            text-decoration: none;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            color: white;\n");
      out.write("            background-color: #007BFF;\n");
      out.write("        }\n");
      out.write("        .back-button:hover {\n");
      out.write("            background-color: #0056b3;\n");
      out.write("        }\n");
      out.write("         \n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"details\">\n");
      out.write("        <h1>Job Details</h1>\n");
      out.write("        ");
 
            String jobTitle = request.getParameter("job_title");
            String companyName = request.getParameter("company_name");

            Connection con = null;
            PreparedStatement pst = null;
            ResultSet rs = null;

            try {
                // Load the database driver and connect to the database
                Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                con = DriverManager.getConnection("jdbc:odbc:jobportal");

                // Query to fetch job details based on job_title and company_name
                String query = "SELECT * FROM jobs WHERE job_title = ? AND company_name = ?";
                pst = con.prepareStatement(query);
                pst.setString(1, jobTitle);
                pst.setString(2, companyName);
                rs = pst.executeQuery();

                if (rs.next()) {
        
      out.write("\n");
      out.write("        <div class=\"job-details\">\n");
      out.write("            <h3>");
      out.print( rs.getString("job_title") );
      out.write(" at ");
      out.print( rs.getString("company_name") );
      out.write("</h3>\n");
      out.write("            <p><strong>Location:</strong> ");
      out.print( rs.getString("location") );
      out.write("</p>\n");
      out.write("            <p><strong>Description:</strong> ");
      out.print( rs.getString("description") );
      out.write("</p>\n");
      out.write("            <p><strong>Salary:</strong> $");
      out.print( rs.getString("salary") );
      out.write("</p>\n");
      out.write("        </div>\n");
      out.write("        <a href=\"apply.jsp?job_title=");
      out.print( rs.getString("job_title") );
      out.write("&company_name=");
      out.print( rs.getString("company_name") );
      out.write("\" \n");
      out.write("           class=\"action-button\">Apply Now</a>\n");
      out.write("        <a href=\"job.jsp\" class=\"back-button\">Back to Jobs</a>\n");
      out.write("        ");
 
                } else {
                    out.println("<p>No job details found for the specified job.</p>");
                }
            } catch (Exception e) {
                out.println("<p>Error: " + e.getMessage() + "</p>");
            } finally {
                // Close the database resources
                if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
                if (pst != null) try { pst.close(); } catch (SQLException ignored) {}
                if (con != null) try { con.close(); } catch (SQLException ignored) {}
            }
        
      out.write("\n");
      out.write("    </div>\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <div class=\"footer\">\n");
      out.write("        <p>&copy; 2025 CareerVista. All rights reserved.</p>\n");
      out.write("        <div class=\"social-icons\">\n");
      out.write("            <div class=\"social-icons\">\n");
      out.write("   <a href=\"https://www.facebook.com\" target=\"_blank\">\n");
      out.write("    <img src=\"https://upload.wikimedia.org/wikipedia/commons/5/51/Facebook_f_logo_%282019%29.svg\" alt=\"Facebook\" width=\"30\">\n");
      out.write("</a>\n");
      out.write("\n");
      out.write("<a href=\"https://www.linkedin.com\" target=\"_blank\">\n");
      out.write("    <img src=\"https://upload.wikimedia.org/wikipedia/commons/8/81/LinkedIn_icon.svg\" alt=\"LinkedIn\" width=\"30\">\n");
      out.write("</a>\n");
      out.write("\n");
      out.write("<a href=\"https://www.instagram.com\" target=\"_blank\">\n");
      out.write("    <img src=\"https://upload.wikimedia.org/wikipedia/commons/e/e7/Instagram_logo_2016.svg\" alt=\"Instagram\" width=\"30\">\n");
      out.write("</a>\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("\n");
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
