package com.ex;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mysql.cj.Session;

public class Patient extends HttpServlet {

	Connection conn = null;
	PreparedStatement ps = null;

	public void init(ServletConfig config) {

		try {
			conn = DatabaseConnection.getDatabaseConn();
		} catch (SQLException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String sql = "insert into patient(p_name,p_age,p_address,p_disease,user_email) values(?,?,?,?,?)";

		PrintWriter pw = response.getWriter();
		HttpSession session = request.getSession();

		String patientName = request.getParameter("patientName");
		int patientAge = Integer.parseInt(request.getParameter("patientAge"));
		String patientAddress = request.getParameter("patientAddress");
		String disease = request.getParameter("disease");

		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, patientName);
			ps.setInt(2, patientAge);
			ps.setString(3, patientAddress);
			ps.setString(4, disease);
			ps.setString(5, (String) session.getAttribute("email"));

			int x = ps.executeUpdate();

			if (x != 0)
				response.sendRedirect("./home.html?msg=Patient added");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
