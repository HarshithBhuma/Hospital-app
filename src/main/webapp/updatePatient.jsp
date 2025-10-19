<%@page import="com.ex.*"%>
<%@page import="java.sql.*"%>


<%
Connection conn = DatabaseConnection.getDatabaseConn();
PreparedStatement ps =conn.prepareStatement("update patient set p_name=?, p_age =?, p_address=?, p_disease=? where pid=?");

ps.setString(1, request.getParameter("patientName"));
ps.setInt(2, Integer.parseInt(request.getParameter("patientAge")));
ps.setString(3, request.getParameter("patientAddress"));
ps.setString(4, request.getParameter("disease"));
ps.setInt(5, Integer.parseInt(request.getParameter("pid")));

int x = ps.executeUpdate();
if(x!=0){
	response.sendRedirect("./viewPatient.jsp?msg=record Updated");
}

%>