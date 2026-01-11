import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/manageUser")
public class manageUser extends HttpServlet {

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String id = request.getParameter("id");
        String fname = request.getParameter("fname");
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone_number = request.getParameter("phone_number");
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String action = request.getParameter("action");

        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");

            if ("add".equals(action)) {
                String sql = "INSERT INTO user(fname, username, email, password, phone_number, gender, address) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, fname);
                ps.setString(2, username);
                ps.setString(3, email);
                ps.setString(4, password);
                ps.setString(5, phone_number);
                ps.setString(6, gender);
                ps.setString(7, address);
            
                
                ps.executeUpdate();
                out.println("<script>alert('User added successfully!'); window.location='manageUser.jsp';</script>");
            } 
            else if ("dlt".equals(action)) {
                String sql = "DELETE FROM user WHERE id=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(id));
                ps.executeUpdate();
                out.println("<script>alert('User deleted successfully!'); window.location='manageUser.jsp';</script>");
            } 
            else if ("update".equals(action)) {
                String sql = "UPDATE user SET fname=?, username=?, email=?, password=?, phone_number=?, gender=?, address=?";
                
                
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, fname);
                ps.setString(2, username);
                ps.setString(3, email);
                ps.setString(4, password);
                ps.setString(5, phone_number);
                ps.setString(6, gender);
                ps.setString(7, address);
                
                
                
                ps.executeUpdate();
                out.println("<script>alert('User updated successfully!'); window.location='manageUser.jsp';</script>");
            }
            con.close();
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
