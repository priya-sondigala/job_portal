package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class mangejobs_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Manage Jobs</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            background-color: #f4f4f9;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("        }\n");
      out.write("        .container {\n");
      out.write("            max-width: 1200px;\n");
      out.write("            margin: 20px auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            background: white;\n");
      out.write("            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);\n");
      out.write("            border-radius: 8px;\n");
      out.write("        }\n");
      out.write("        .header {\n");
      out.write("            text-align: center;\n");
      out.write("            padding-bottom: 20px;\n");
      out.write("            border-bottom: 1px solid #ddd;\n");
      out.write("        }\n");
      out.write("        .form-group {\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("        }\n");
      out.write("        .form-group label {\n");
      out.write("            display: block;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        .form-group input,\n");
      out.write("        .form-group textarea {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            margin-top: 5px;\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            border-radius: 4px;\n");
      out.write("        }\n");
      out.write("        .btn {\n");
      out.write("            padding: 10px 20px;\n");
      out.write("            color: white;\n");
      out.write("            background-color: #3498db;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("        .btn:hover {\n");
      out.write("            background-color: #2980b9;\n");
      out.write("        }\n");
      out.write("        table {\n");
      out.write("            width: 100%;\n");
      out.write("            border-collapse: collapse;\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("        table th,\n");
      out.write("        table td {\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            padding: 10px;\n");
      out.write("            text-align: left;\n");
      out.write("        }\n");
      out.write("        table th {\n");
      out.write("            background-color: #f4f4f9;\n");
      out.write("        }\n");
      out.write("        .action-btn {\n");
      out.write("            padding: 5px 10px;\n");
      out.write("            color: white;\n");
      out.write("            background-color: #e74c3c;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("        .action-btn:hover {\n");
      out.write("            background-color: #c0392b;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h2>Job Management</h2>\n");
      out.write("        <table>\n");
      out.write("            <tr>\n");
      out.write("                <th>job_title</th>\n");
      out.write("                <th>company_name</th>\n");
      out.write("                <th>location</th>\n");
      out.write("                <th>description</th>\n");
      out.write("                <th>salary</th>\n");
      out.write("            </tr>\n");
      out.write("\n");
      out.write("            ");

                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM jobs");

                    while (rs.next()) {
                        String s1 = rs.getString("job_title");
                        String s2 = rs.getString("company_name");
                        String s3 = rs.getString("location");
                        String s4 = rs.getString("description");
                        String s5 = rs.getString("salary");
                        
            
      out.write("\n");
      out.write("            <tr>\n");
      out.write("                <td>");
      out.print( s1 );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( s2 );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( s3 );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( s4 );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( s5 );
      out.write("</td>\n");
      out.write("                \n");
      out.write("                <td>\n");
      out.write("                    <form method=\"post\" action=\"mangejobs\">\n");
      out.write("                        <input type=\"hidden\" name=\"job_title\" value=\"");
      out.print( s1 );
      out.write("\">\n");
      out.write("                        <input type=\"hidden\" name=\"company_name\" value=\"");
      out.print( s2 );
      out.write("\">\n");
      out.write("                        <input type=\"hidden\" name=\"location\" value=\"");
      out.print( s3 );
      out.write("\">\n");
      out.write("                        <input type=\"hidden\" name=\"descripton\" value=\"");
      out.print( s4 );
      out.write("\">\n");
      out.write("                        <input type=\"hidden\" name=\"salary\" value=\"");
      out.print( s5 );
      out.write("\">\n");
      out.write("                        <button type=\"submit\" name=\"action\" value=\"dlt\" class=\" btn-delete\">Delete</button>\n");
      out.write("                    </form>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("            ");

                    }
                    con.close();
                } catch (Exception e) {
                    out.println("Error: " + e.getMessage());
                }
            
      out.write("\n");
      out.write("        </table>\n");
      out.write("\n");
      out.write("        <h3>Add New Job</h3>\n");
      out.write("        <form method=\"post\" action=\"mangejobs\">\n");
      out.write("            <input type=\"text\" name=\"job_title\" placeholder=\"job_title\" required>\n");
      out.write("            <input type=\"text\" name=\"company_name\" placeholder=\"company_name\" required>\n");
      out.write("            <input type=\"text\" name=\"location\" placeholder=\"location\" required>\n");
      out.write("            <input type=\"texta\" name=\"description\" placeholder=\"description\" required>\n");
      out.write("            <input type=\"text\" name=\"salary\" placeholder=\"salary\" required>\n");
      out.write("            <button type=\"submit\" name=\"action\" value=\"add\" class=\"btn-add\">Add job</button>\n");
      out.write("        </form>\n");
      out.write("        \n");
      out.write("         <h3>Update Job</h3>\n");
      out.write("        <form method=\"post\" action=\"mangejobs\">\n");
      out.write("            <input type=\"text\" name=\"job_title\" placeholder=\"job_title\" required>\n");
      out.write("            <input type=\"text\" name=\"company_name\" placeholder=\"company_name\">\n");
      out.write("            <input type=\"text\" name=\"location\" placeholder=\"location\">\n");
      out.write("            <input type=\"texta\" name=\"description\" placeholder=\"description\">\n");
      out.write("            <input type=\"text\" name=\"salary\" placeholder=\"salary\">\n");
      out.write("            <button type=\"submit\" name=\"action\" value=\"update\" class=\"btn-add\">update job</button>\n");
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
