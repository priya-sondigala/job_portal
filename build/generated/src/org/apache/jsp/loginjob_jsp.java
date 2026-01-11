package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class loginjob_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Search Jobs - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            background: url('img/img11.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("        }\n");
      out.write("        .navbar {\n");
      out.write("            background-color: rgba(0, 0, 0, 0.85);\n");
      out.write("            color: white;\n");
      out.write("            padding: 15px 5px;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: space-between;\n");
      out.write("            align-items: center;\n");
      out.write("            width: 100%;\n");
      out.write("            position: fixed;\n");
      out.write("            top: 0;\n");
      out.write("            z-index: 1000;\n");
      out.write("            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);\n");
      out.write("        }\n");
      out.write("        .navbar .logo a {\n");
      out.write("            color: #f39c12;\n");
      out.write("            text-decoration: none;\n");
      out.write("            font-size: 24px;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        .navbar .menu a {\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            font-size: 16px;\n");
      out.write("            margin: 0 15px;\n");
      out.write("            \n");
      out.write("        }\n");
      out.write("        .navbar .menu a:hover {\n");
      out.write("            color: #f39c12;\n");
      out.write("            text-decoration: underline;\n");
      out.write("        }\n");
      out.write("        .about-section {\n");
      out.write("            max-width: 900px;\n");
      out.write("            margin: 100px auto;\n");
      out.write("            text-align: center;\n");
      out.write("            padding: 50px;\n");
      out.write("            background: white;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("         /* Footer */\n");
      out.write("        .footer {\n");
      out.write("            background: rgba(0, 0, 0, 0.85);\n");
      out.write("            color: white;\n");
      out.write("            text-align: center;\n");
      out.write("            padding: 50px;\n");
      out.write("            position: fixed;\n");
      out.write("            bottom: 0;\n");
      out.write("            width: 100%;\n");
      out.write("        }\n");
      out.write("        .search-container {\n");
      out.write("            text-align: center;\n");
      out.write("            margin-top: 90px;\n");
      out.write("            padding: 20px;\n");
      out.write("            background: rgba(255, 255, 255, 0.9);\n");
      out.write("            max-width: 600px;\n");
      out.write("            margin-left: auto;\n");
      out.write("            margin-right: auto;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("        }\n");
      out.write("        .search-container input {\n");
      out.write("            padding: 10px;\n");
      out.write("            width: 80%;\n");
      out.write("            margin: 10px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 5px;\n");
      out.write("        }\n");
      out.write("        .search-container button {\n");
      out.write("            padding: 10px 15px;\n");
      out.write("            background-color: #007BFF;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("        .search-container button:hover {\n");
      out.write("            background-color: #0056b3;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .job-listing {\n");
      out.write("            padding: 20px;\n");
      out.write("            background: white;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            margin: 20px auto;\n");
      out.write("            width: 80%;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        .apply-button {\n");
      out.write("            padding: 10px 15px;\n");
      out.write("            background-color: #28a745;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            margin-top: 10px;\n");
      out.write("            display: block !important;\n");
      out.write("            visibility: visible !important;\n");
      out.write("        }\n");
      out.write("        .apply-button:hover {\n");
      out.write("            background-color: #218838;\n");
      out.write("        }\n");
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
      out.write("\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"navbar\">\n");
      out.write("        <div class=\"logo\">           \n");
      out.write("            <img src=\"img/logo.png\" alt=\"CareerVista Logo\" height=\"40\" style=\"vertical-align: middle;\">\n");
      out.write("            <span style=\"color: white;\">Career</span><span style=\"color: #3498db\">Vista</span>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"menu\">\n");
      out.write("            <a href=\"home.jsp\">Home</a>\n");
      out.write("            <a href=\"about.jsp\">About</a>\n");
      out.write("            <a href=\"job.jsp\">Jobs</a>\n");
      out.write("            <a href=\"logincontact.jsp\">Contact</a>\n");
      out.write("            \n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("    <div class=\"search-container\">\n");
      out.write("        <h2>Search for a Job</h2>\n");
      out.write("        <form action=\"job\" >\n");
      out.write("            <input type=\"text\" name=\"job_title\" placeholder=\"Enter Job Title\" required>\n");
      out.write("            <input type=\"text\" name=\"location\" placeholder=\"Enter Location\" required>\n");
      out.write("            <button type=\"submit\" value=\"search\">Search</button>\n");
      out.write("        </form>\n");
      out.write("    </div>\n");
      out.write("    \n");
      out.write("    <!-- Jobs Section -->\n");
      out.write("    <div class=\"jobs\">\n");
      out.write("        <div class=\"job-listings-container\">\n");
      out.write("            ");
 
                Connection con = null;
                Statement st = null;
                ResultSet rs = null;
                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    st = con.createStatement();
                    rs = st.executeQuery("SELECT * FROM jobs");

                    while (rs.next()) {
                        String jobTitle = rs.getString("job_title");
                        String companyName = rs.getString("company_name");
            
      out.write("\n");
      out.write("            <div class=\"job-listing\">\n");
      out.write("                <h3>");
      out.print( jobTitle );
      out.write("</h3>\n");
      out.write("                <p><strong>Location:</strong> ");
      out.print( rs.getString("location") );
      out.write("</p>\n");
      out.write("                <p><strong>Company:</strong> ");
      out.print( companyName );
      out.write("</p>\n");
      out.write("                <p><strong>Description:</strong> ");
      out.print( rs.getString("description") );
      out.write("</p>\n");
      out.write("                <p><strong>Salary:</strong> ");
      out.print( rs.getString("salary") );
      out.write("</p>\n");
      out.write("                <a href=\"loginapply.jsp?job_title=");
      out.print( jobTitle );
      out.write("&company_name=");
      out.print( companyName );
      out.write("\" \n");
      out.write("                   class=\"action-button apply-now\">Apply Now</a>\n");
      out.write("            </div>\n");
      out.write("            ");
 
                    }
                } catch (Exception e) {
                    out.println("<p>Error: " + e.getMessage() + "</p>");
                } finally {
                    if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
                    if (st != null) try { st.close(); } catch (SQLException ignored) {}
                    if (con != null) try { con.close(); } catch (SQLException ignored) {}
                }
            
      out.write("\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("    <!-- Footer -->\n");
      out.write("    <div class=\"footer\">\n");
      out.write("        <p>&copy; 2025 CareerVista. All rights reserved.</p>\n");
      out.write("     </div>\n");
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
