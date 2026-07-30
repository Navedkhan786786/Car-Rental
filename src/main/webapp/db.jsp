<%@ page import="java.sql.*" %>

<%
String url = "jdbc:mysql://localhost:3306/car_rental";
String user = "root";
String pass = "root";

Connection con = null;

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    con = DriverManager.getConnection(url, user, pass);
} catch(Exception e) {
    out.println("Database Connection Error: " + e);
}
%>