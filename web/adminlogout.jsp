<%@ page session="true" %>
<%
    session.invalidate(); // End session
    response.sendRedirect("home.jsp"); // Redirect to home page
%>
