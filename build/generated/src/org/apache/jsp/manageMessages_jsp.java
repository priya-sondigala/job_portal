package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class manageMessages_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Manage Messages</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            background-color: #f4f4f9;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("        }\n");
      out.write("        .container {\n");
      out.write("            max-width: 900px;\n");
      out.write("            margin: 40px auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            background: white;\n");
      out.write("            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);\n");
      out.write("            border-radius: 8px;\n");
      out.write("        }\n");
      out.write("        h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        table {\n");
      out.write("            width: 100%;\n");
      out.write("            border-collapse: collapse;\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("        table th, table td {\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            padding: 12px;\n");
      out.write("            text-align: left;\n");
      out.write("        }\n");
      out.write("        table th {\n");
      out.write("            background-color: #f8f9fa;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("        .btn {\n");
      out.write("            padding: 8px 15px;\n");
      out.write("            color: white;\n");
      out.write("            background-color: #3498db;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            text-decoration: none;\n");
      out.write("            display: inline-block;\n");
      out.write("        }\n");
      out.write("        .btn:hover {\n");
      out.write("            background-color: #2980b9;\n");
      out.write("        }\n");
      out.write("        .form-group {\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("        .form-group label {\n");
      out.write("            display: block;\n");
      out.write("            font-weight: bold;\n");
      out.write("            margin-bottom: 5px;\n");
      out.write("        }\n");
      out.write("        .form-group textarea {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            margin-bottom: 10px;\n");
      out.write("        }\n");
      out.write("        .response {\n");
      out.write("            font-size: 14px;\n");
      out.write("            color: #555;\n");
      out.write("            background: #eef;\n");
      out.write("            padding: 10px;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            margin-top: 10px;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h2>User Messages</h2>\n");
      out.write("        <table>\n");
      out.write("            <tr>\n");
      out.write("                <th>Name</th>\n");
      out.write("                <th>Email</th>\n");
      out.write("                <th>Message</th>\n");
      out.write("                <th>Response</th>\n");
      out.write("                <th>Action</th>\n");
      out.write("            </tr>\n");
      out.write("            ");

                try {
                    Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM contact_message");

                    while (rs.next()) {
                        String name = rs.getString("name");
                        String email = rs.getString("email");
                        String message = rs.getString("message");

                        // Fetch response for this email
                        PreparedStatement ps = con.prepareStatement("SELECT response_text FROM responses WHERE email = ?");
                        ps.setString(1, email);
                        ResultSet rsResponse = ps.executeQuery();

                        String responseText = "";
                        if (rsResponse.next()) {
                            responseText = rsResponse.getString("response_text");
                        }
            
      out.write("\n");
      out.write("            <tr>\n");
      out.write("                <td>");
      out.print( name );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( email );
      out.write("</td>\n");
      out.write("                <td>");
      out.print( message );
      out.write("</td>\n");
      out.write("                <td>\n");
      out.write("                    ");
 if (!responseText.isEmpty()) { 
      out.write("\n");
      out.write("                        <div class=\"response\">");
      out.print( responseText );
      out.write("</div>\n");
      out.write("                    ");
 } else { 
      out.write("\n");
      out.write("                        <i>No response yet</i>\n");
      out.write("                    ");
 } 
      out.write("\n");
      out.write("                </td>\n");
      out.write("                <td>\n");
      out.write("                    <form method=\"post\" action=\"manageMessages\">\n");
      out.write("                        <input type=\"hidden\" name=\"email\" value=\"");
      out.print( email );
      out.write("\">\n");
      out.write("                        <textarea name=\"response\" placeholder=\"Type your response here...\" required></textarea>\n");
      out.write("                        <button type=\"submit\" class=\"btn\">Send Response</button>\n");
      out.write("                    </form>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("            ");

                        rsResponse.close();
                        ps.close();
                    }
                    rs.close();
                    st.close();
                    con.close();
                } catch (Exception e) {
                    out.println("Error: " + e.getMessage());
                }
            
      out.write("\n");
      out.write("        </table>\n");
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
