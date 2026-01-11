package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class about_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>About Us | CareerVista</title>\n");
      out.write("    <link href=\"https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap\" rel=\"stylesheet\">\n");
      out.write("    <script src=\"https://kit.fontawesome.com/a076d05399.js\" crossorigin=\"anonymous\"></script>\n");
      out.write("    <style>\n");
      out.write("        * {\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            box-sizing: border-box;\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("        }\n");
      out.write("        body {\n");
      out.write("            background: url('img/img18.jpg') no-repeat center center fixed;\n");
      out.write("            background-size: cover;\n");
      out.write("            \n");
      out.write("        }\n");
      out.write("        .navbar {\n");
      out.write("            background-color: rgba(0, 0, 0, 0.85);\n");
      out.write("            color: white;\n");
      out.write("            padding: 15px 30px;\n");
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
      out.write("        .about-section h1 {\n");
      out.write("            font-size: 2.5rem;\n");
      out.write("            color: #333;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .about-section p {\n");
      out.write("            font-size: 1.2rem;\n");
      out.write("            color: #666;\n");
      out.write("            line-height: 1.8;\n");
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
      out.write("    <div class=\"navbar\">\n");
      out.write("        <div class=\"logo\">           \n");
      out.write("            <img src=\"img/logo.png\" alt=\"CareerVista Logo\" height=\"40\" style=\"vertical-align: middle;\">\n");
      out.write("            <span style=\"color: white;\">Career</span><span style=\"color: #3498db\">Vista</span>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"menu\">\n");
      out.write("            <a href=\"home.jsp\">Home</a>\n");
      out.write("            <a href=\"about.jsp\">About</a>\n");
      out.write("            <a href=\"job.jsp\">Jobs</a>\n");
      out.write("            <a href=\"contact.jsp\">Contact</a>\n");
      out.write("            \n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("    <div class=\"about-section\">\n");
      out.write("        <h1>About CareerVista</h1>\n");
      out.write("        <p>CareerVista is a leading job portal designed to connect job seekers with top employers worldwide. Our mission is to make job hunting easy, efficient, and rewarding. Whether you are a fresh graduate or an experienced professional, we provide the right platform to explore endless career opportunities.</p>\n");
      out.write("        <p>We partner with top organizations and recruiters to bring you the best job listings, career resources, and networking opportunities. Join us today and take the next step towards your dream job!</p>\n");
      out.write("    </div>\n");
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
