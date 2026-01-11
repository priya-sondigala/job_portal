import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

@WebServlet(urlPatterns = {"/contact"})
public class contact extends HttpServlet {
    
    Connection con;
    PreparedStatement pt;
    
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
        
        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            con = DriverManager.getConnection("jdbc:odbc:jobportal");
            
            String query = "INSERT INTO contact_message(name, email, message) VALUES (?, ?, ?)";
            pt = con.prepareStatement(query);
            pt.setString(1, name);
            pt.setString(2, email);
            pt.setString(3, message);
            pt.executeUpdate();
            
            out.println("<script>alert('Message sent successfully!'); window.location='contact.jsp';</script>");
        } catch (Exception e) {
            out.println("<script>alert('Error: " + e.getMessage() + "'); window.location='contact.jsp';</script>");
        } finally {
            try {
                if (pt != null) pt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                out.println("<script>alert('Database error: " + e.getMessage() + "');</script>");
            }
        }
        out.close();
    }
}
