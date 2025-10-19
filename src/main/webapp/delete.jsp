
<%@page import="com.ex.*" %>
<%@page import="java.sql.*" %>



<%
Connection conn = DatabaseConnection.getDatabaseConn();
PreparedStatement ps = conn.prepareStatement("delete from patient where pid=?");

int pid = Integer.parseInt(request.getParameter("id"));

ps.setInt(1, pid);

int x = ps.executeUpdate();
if(x!=0)
	response.sendRedirect("./viewPatient.jsp?msg=Patient deleted");

%>
