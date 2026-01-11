import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

@WebServlet(urlPatterns = {"/job"})
public class job extends HttpServlet {

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        String jobTitle = request.getParameter("job_title");
        String location = request.getParameter("location");

        try {
            // Load JDBC-ODBC driver
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            con = DriverManager.getConnection("jdbc:odbc:jobportal");
            st = con.createStatement();

            // Safe query construction
            String query = "SELECT * FROM jobs";
            if (jobTitle != null && !jobTitle.trim().isEmpty() && location != null && !location.trim().isEmpty()) {
                query += " WHERE job_title LIKE '%" + jobTitle.trim() + "%' AND location LIKE '%" + location.trim() + "%'";
            }

            rs = st.executeQuery(query);

            // Start HTML
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Search Jobs - Job Portal</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background: url('img/img11.jpg') no-repeat center center fixed; background-size: cover; margin: 0; padding: 0; }");
            out.println(".search-container { text-align: center; margin-top: 90px; padding: 20px; background: rgba(255, 255, 255, 0.9); max-width: 600px; margin-left: auto; margin-right: auto; border-radius: 10px; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2); }");
            out.println(".search-container input { padding: 10px; width: 80%; margin: 10px; border: 1px solid #ccc; border-radius: 5px; }");
            out.println(".search-container button { padding: 10px 15px; background-color: #007BFF; color: white; border: none; border-radius: 5px; cursor: pointer; }");
            out.println(".search-container button:hover { background-color: #0056b3; }");
            out.println(".job-listing { padding: 20px; background: white; border-radius: 10px; margin: 20px auto; width: 80%; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2); text-align: center; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");

            // Search Form
            out.println("<div class='search-container'>");
            out.println("<h2>Search for a Job</h2>");
            out.println("<form action='job' method='GET'>");
            out.println("<input type='text' name='job_title' placeholder='Enter Job Title' value='" + (jobTitle != null ? jobTitle : "") + "' required>");
            out.println("<input type='text' name='location' placeholder='Enter Location' value='" + (location != null ? location : "") + "' required>");
            out.println("<button type='submit'>Search</button>");
            out.println("</form>");
            out.println("</div>");

            boolean jobsFound = false;
            while (rs.next()) {
                jobsFound = true;
                out.println("<div class='job-listing'>");
                out.println("<h3>" + rs.getString("job_title") + "</h3>");
                out.println("<p><strong>Location:</strong> " + rs.getString("location") + "</p>");
                out.println("<p><strong>Company:</strong> " + rs.getString("company_name") + "</p>");
                out.println("<p><strong>Description:</strong> " + rs.getString("description") + "</p>");
                out.println("<p><strong>Salary:</strong> " + rs.getString("salary") + "</p>");
                out.println("<a href='apply.jsp?job_title=" + rs.getString("job_title") + "&company_name=" + rs.getString("company_name") + "' class='apply-button'>Apply Now</a>");
                out.println("</div>");
            }

            if (!jobsFound) {
                out.println("<p style='text-align:center; color:red;'>No jobs found for your search criteria.</p>");
            }

            // Footer
            out.println("<div class='footer'><p>&copy; 2025 CareerVista. All rights reserved.</p></div>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            out.println();
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (SQLException ignored) {}
        }
    }
}
