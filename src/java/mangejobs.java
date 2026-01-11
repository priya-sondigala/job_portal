import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

@WebServlet(urlPatterns = {"/mangejobs"})
public class mangejobs extends HttpServlet {
    
    Connection con;
    Statement st;

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String jobTitle = request.getParameter("job_title");
        String companyName = request.getParameter("company_name");
        String location = request.getParameter("location");
        String description = request.getParameter("description");
        String salary = request.getParameter("salary");
        String action = request.getParameter("action");
        
        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            con = DriverManager.getConnection("jdbc:odbc:jobportal");
            st = con.createStatement();
            
            if ("add".equals(action)) {
    st.executeUpdate("INSERT INTO jobs(job_title, company_name, location, description, salary) VALUES ('" + jobTitle + "', '" + companyName + "', '" + location + "', '" + description + "', '" + salary + "')");
    out.println("<script>alert('Job added successfully!'); window.location='mangejobs.jsp';</script>");
} 
else if ("dlt".equals(action)) {
    st.executeUpdate("DELETE FROM jobs WHERE job_title='" + jobTitle + "'");
    out.println("<script>alert('Job deleted successfully!'); window.location='mangejobs.jsp';</script>");
} 
else if ("update".equals(action)) {
    st.executeUpdate("UPDATE jobs SET company_name='" + companyName + "', location='" + location + "', description='" + description + "', salary='" + salary + "' WHERE job_title='" + jobTitle + "'");
    out.println("<script>alert('Job updated successfully!'); window.location='mangejobs.jsp';</script>");
}

            
            con.close();
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
