<!DOCTYPE html>
<html>

<body bgcolor="orange" align="center">

<h1 align='center'> Welcome to Hospital Application </h1>
<br><br><br>


<a href="addPatient.html">Add Patient</a> |
<a href ="viewPatient.jsp">View Patient</a> |

<a href ="profile.jsp">Profile</a><hr>
<a href ="index.html">Logout</a><br><br>

<form action="search.jsp" align="center">
<input type="text" style="width:250px;" name="search" placeHolder="patient name,age, address or disease">
<input type="submit" value="search">
</form>
<br><br>

<table border="2" width="400" height="200" cellPadding="20" align="center">
<tr>
<td>Id</td><td>Name</td><td>Age</td><td>Address</td><td>Disease</td>

<%@page import="com.ex.*" %>
<%@page import = "java.sql.*"%>

<%
Connection conn = DatabaseConnection.getDatabaseConn();
String search = request.getParameter("search");
String email = (String)session.getAttribute("email");
PreparedStatement ps = conn.prepareStatement("select * from patient where user_email=? and p_name like '%"+search+"%' or p_age like '%"+search+"%' or p_address like '%"+search+"%' or p_disease like '%"+search+"%'");

ps.setString(1, email);
ResultSet rs = ps.executeQuery();

while(rs.next()){
%>
<tr>
<td><%=rs.getInt(1)%></td><td><%=rs.getString(2)%></td><td><%=rs.getInt(3)%></td><td><%=rs.getString(4)%></td><td><%=rs.getString(5)%></td>
<td><a href="delete.jsp?id=<%=rs.getInt(1)%>">Delete</a></td>
<td><a href="update.jsp?id=<%=rs.getInt(1)%>">Update</a></td>
</tr>
<%}%>


</table>

</body>

</html>