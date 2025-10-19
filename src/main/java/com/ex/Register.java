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

public class Register extends HttpServlet {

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

		String sql = "insert into user(name,email, phone, password, address) values(?,?,?,?,?)";

		PrintWriter pw = response.getWriter();

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		int phone = Integer.parseInt(request.getParameter("phone"));
		String password = request.getParameter("password");
		String address = request.getParameter("address");

		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, phone);
			ps.setString(4, password);
			ps.setString(5, address);

			int x = ps.executeUpdate();

			if (x != 0) {
				response.sendRedirect("./login.html?msg=user registered");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
