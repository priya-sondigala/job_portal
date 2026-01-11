import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

@WebServlet("/manageapplication")
public class manageapplication extends HttpServlet {
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String responseMessage = request.getParameter("response");

        try {
            // Load database driver
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            Connection con = DriverManager.getConnection("jdbc:odbc:jobportal");

            // Check if a response already exists for this email
            String checkQuery = "SELECT * FROM app_responses WHERE email = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Update the existing response
                String updateQuery = "UPDATE app_responses SET response_text = ? WHERE email = ?";
                try (PreparedStatement updateStmt = con.prepareStatement(updateQuery)) {
                    updateStmt.setString(1, responseMessage);
                    updateStmt.setString(2, email);
                    updateStmt.executeUpdate();
                }
            } else {
                // Insert a new response if no existing response is found
                String insertQuery = "INSERT INTO app_responses (email, response_text) VALUES (?, ?)";
                try (PreparedStatement insertStmt = con.prepareStatement(insertQuery)) {
                    insertStmt.setString(1, email);
                    insertStmt.setString(2, responseMessage);
                    insertStmt.executeUpdate();
                }
            }

            // Close resources
            rs.close();
            checkStmt.close();
            con.close();

            // Show confirmation and redirect back
            out.println("<script>alert('Response sent successfully!'); window.location='manageMessages.jsp';</script>");

        } catch (Exception e) {
            out.println("<script>alert('Error: " + e.getMessage() + "'); window.location='manageMessages.jsp';</script>");
        }
    }
}
