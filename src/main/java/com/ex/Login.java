package com.ex;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Login extends HttpServlet {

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

		String sql = "select * from user where email=? and password=?";

		PrintWriter pw = response.getWriter();

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			HttpSession hs = request.getSession();

			HttpSession session = request.getSession();
			session.setAttribute("email", email);

			if (rs.next()) {
				hs.setAttribute("email", email);
				hs.setAttribute("id", rs.getInt(1));
				response.sendRedirect("./home.html?msg=Logged in");
			} else {
				response.sendRedirect("./register.html?msg=User not registered");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
