<!DOCTYPE html>
<html>

<body bgcolor="orange" align="center">

<h1 align='center'> Welcome to Hospital Application </h1>
<br><br><br>
<a href="addPatient.html">Add Patient</a> |
<a href ="viewPatient.jsp">View Patient</a> |
<a href ="profile.jsp">Profile</a><hr>
<a href ="index.html">Logout</a>

<table border="2" width="400" height="200" celPadding="20" align="center">

<tr> 
<td>Id</td><td>Name</td><td>Email</td><td>Phone</td><td>Address</td>
</tr>

<%@page import="com.ex.*"%>
<%@page import="java.sql.*" %>

<%
Connection conn = DatabaseConnection.getDatabaseConn();
PreparedStatement ps = conn.prepareStatement("select * from user where email=?");

String email = (String)session.getAttribute("email");

ps.setString(1, email);

ResultSet rs = ps.executeQuery();

while(rs.next()){
%>	
<tr>
<td><%=rs.getInt(1)%></td> <td><%=rs.getString(2)%></td> <td><%=rs.getString(3)%></td> <td><%=rs.getInt(4)%></td> <td><%=rs.getString(6)%></td>
</tr>
<% }%>

</table>

</body>

</html>