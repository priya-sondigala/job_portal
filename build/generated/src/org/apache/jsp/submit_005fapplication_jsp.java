package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class submit_005fapplication_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Application Submitted - Job Portal</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            background: url('img/img7.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("        }\n");
      out.write("        .confirmation {\n");
      out.write("            background: rgba(255, 255, 255, 0.9);\n");
      out.write("            max-width: 600px;\n");
      out.write("            margin: 50px auto;\n");
      out.write("            padding: 30px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);\n");
      out.write("        }\n");
      out.write("        .confirmation h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .confirmation p {\n");
      out.write("            font-size: 1.2rem;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .confirmation .details {\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("        .confirmation .back-button {\n");
      out.write("            display: inline-block;\n");
      out.write("            padding: 10px 20px;\n");
      out.write("            background: #007BFF;\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            margin-top: 30px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        .confirmation .back-button:hover {\n");
      out.write("            background: #0056b3;\n");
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
      out.write("\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"confirmation\">\n");
      out.write("        <h2>Application Submitted Successfully!</h2>\n");
      out.write("        ");
 
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String resume = request.getParameter("resume");
            String jobId = request.getParameter("jobId");
            
            // Here you can save the application data to the database or a file if needed.
            // For now, we'll just display the application details for confirmation.

            // Sample data display (you can replace this with actual DB storage logic)
            String jobTitle = "Software Engineer"; // Replace with dynamic job title based on jobId
        
      out.write("\n");
      out.write("\n");
      out.write("        <p>Thank you, <strong>");
      out.print( name );
      out.write("</strong>, for applying for the position of <strong>");
      out.print( jobTitle );
      out.write("</strong>.</p>\n");
      out.write("        <p>We have received your application details:</p>\n");
      out.write("\n");
      out.write("        <div class=\"details\">\n");
      out.write("            <p><strong>Name:</strong> ");
      out.print( name );
      out.write("</p>\n");
      out.write("            <p><strong>Email:</strong> ");
      out.print( email );
      out.write("</p>\n");
      out.write("            <p><strong>Resume:</strong> ");
      out.print( resume );
      out.write("</p>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <a href=\"job.jsp\" class=\"back-button\">Back to Job Listings</a>\n");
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
