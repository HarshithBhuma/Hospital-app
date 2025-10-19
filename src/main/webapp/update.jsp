<!DOCTYPE html>
<html>

<body bgcolor="orange" align="center">

<h1 align='center'> Welcome to Hospital Application </h1>
<br><br><br>

<a href="addPatient.html">Add Patient</a> |
<a href ="viewPatient.jsp">View Patient</a> |
<a href ="profile.jsp">Profile</a><hr>
<a href ="index.html">Logout</a><br><br>

<%@page import = "com.ex.*" %>
<%@page import = "java.sql.*" %>
<%
Connection conn = DatabaseConnection.getDatabaseConn();
int id = Integer.parseInt(request.getParameter("id"));
PreparedStatement ps = conn.prepareStatement("select * from patient where pid=?");
ps.setInt(1, id);
ResultSet rs = ps.executeQuery();

if(rs.next()){
%>
<form action="./updatePatient.jsp" method="post" align="center">
<input type="hidden" name ="pid" value=<%=rs.getString(1)%>>
<input type="text" name="patientName" value=<%=rs.getString(2)%>>
<input type="number" name="patientAge" value=<%=rs.getString(3)%>>
<input type="text" name="patientAddress" value=<%=rs.getString(4)%>>
<input type="text" name="disease" value=<%=rs.getString(5)%>>
<input type="submit" value = "Update the patient">
</form>

<%} %>

</body>
</html>