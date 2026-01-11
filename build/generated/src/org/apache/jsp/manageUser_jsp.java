package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class manageUser_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Manage Users</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            background-color: #f4f4f9;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("        }\n");
      out.write("        .container {\n");
      out.write("            max-width: 900px;\n");
      out.write("            margin: 50px auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            background-color: white;\n");
      out.write("            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);\n");
      out.write("            border-radius: 8px;\n");
      out.write("        }\n");
      out.write("        table {\n");
      out.write("            width: 100%;\n");
      out.write("            border-collapse: collapse;\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("        table, th, td {\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            padding: 10px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        th {\n");
      out.write("            background-color: #3498db;\n");
      out.write("            color: white;\n");
      out.write("        }\n");
      out.write("        .btn {\n");
      out.write("            padding: 8px 15px;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("        .btn-edit {\n");
      out.write("            background-color: #f39c12;\n");
      out.write("        }\n");
      out.write("        .btn-delete {\n");
      out.write("            background-color: #e74c3c;\n");
      out.write("        }\n");
      out.write("        .btn:hover {\n");
      out.write("            opacity: 0.8;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h2>User Management</h2>\n");
      out.write("        <table>\n");
      out.write("            <tr>\n");
      out.write("                <th>ID</th>\n");
      out.write("                <th>Full Name</th>\n");
      out.write("                <th>Username</th>\n");
      out.write("                <th>Email</th>\n");
      out.write("                <th>Phone</th>\n");
      out.write("                <th>Gender</th>\n");
      out.write("                <th>Address</th>\n");
      out.write("                <th>Actions</th>\n");
      out.write("            </tr>\n");
      out.write("            ");

                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM user");

                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String fname = rs.getString("fname");
                        String username = rs.getString("username");
                        String email = rs.getString("email");
                        String phone_number = rs.getString("phone_number");
                        String gender = rs.getString("gender");
                        String address = rs.getString("address");
                        
            
      out.write("\n");
      out.write("            <tr>\n");
      out.write("                <td>");
      out.print( id );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( fname );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( username );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( email );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( phone_number );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( gender );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( address );
      out.write("</td>\n");
      out.write("                <td>\n");
      out.write("                    <form method=\"post\" action=\"manageUser\" enctype=\"multipart/form-data\">\n");
      out.write("                        <input type=\"hidden\" name=\"id\" value=\"");
      out.print( id );
      out.write("\">\n");
      out.write("                        <button type=\"submit\" name=\"action\" value=\"update\" class=\"btn btn-edit\">Edit</button>\n");
      out.write("                        <button type=\"submit\" name=\"action\" value=\"dlt\" class=\"btn btn-delete\">Delete</button>\n");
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
      out.write("        <h3>Add New User</h3>\n");
      out.write("        <form method=\"post\" action=\"manageUser\" enctype=\"multipart/form-data\">\n");
      out.write("            <input type=\"text\" name=\"fname\" placeholder=\"Full Name\" required>\n");
      out.write("            <input type=\"text\" name=\"username\" placeholder=\"Username\" required>\n");
      out.write("            <input type=\"email\" name=\"email\" placeholder=\"Email\" required>\n");
      out.write("            <input type=\"password\" name=\"password\" placeholder=\"Password\" required>\n");
      out.write("            <input type=\"text\" name=\"phone_number\" placeholder=\"Phone Number\" required pattern=\"\\d{10}\">\n");
      out.write("            <select name=\"gender\" required>\n");
      out.write("                <option value=\"Male\">Male</option>\n");
      out.write("                <option value=\"Female\">Female</option>\n");
      out.write("                <option value=\"Other\">Other</option>\n");
      out.write("            </select>\n");
      out.write("            <input type=\"text\" name=\"address\" placeholder=\"Address\" required>\n");
      out.write("            \n");
      out.write("            <button type=\"submit\" class=\"btn\">Add User</button>\n");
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
