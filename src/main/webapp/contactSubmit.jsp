<%@ page import="java.sql.*" %>
<%@ include file="db.jsp" %>

<%
request.setCharacterEncoding("UTF-8");

String name = request.getParameter("name");
String email = request.getParameter("email");
String subject = request.getParameter("subject");
String message = request.getParameter("message");

PreparedStatement pst = null;
int status = 0;

try {
    String sql = "INSERT INTO contact(name, email, subject, message) VALUES(?,?,?,?)";
    pst = con.prepareStatement(sql);
    pst.setString(1, name);
    pst.setString(2, email);
    pst.setString(3, subject);
    pst.setString(4, message);

    status = pst.executeUpdate();
} catch(Exception e) {
    out.println("Error: " + e);
    e.printStackTrace();
} finally {
    try { if(pst != null) pst.close(); } catch(Exception ex) {}
    /* don't close 'con' here if shared — लेकिन अगर आप हर include में नया con बनाते हैं तो close कर सकते हैं */
}
%>

<%
if(status > 0){
%>
    <script>
        alert("Message Sent Successfully!");
        window.location = "contact.jsp";
    </script>
<%
} else {
%>
    <script>
        alert("Something went wrong!");
        window.location = "contact.jsp";
    </script>
<%
}
%>
