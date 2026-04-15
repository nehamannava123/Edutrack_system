package com.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

import com.db.DBConnection;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // ✅ Get connection
            Connection con = DBConnection.getConnection();

            if (con == null) {
                out.println("<h2>❌ Database Connection Failed</h2>");
                return;
            }

            // ✅ Insert data
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(name,email,course,password) VALUES(?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.setString(4, password);

            int result = ps.executeUpdate();

            System.out.println("Inserted rows: " + result);

            if (result > 0) {
                out.println("<h2>✅ Registered Successfully!</h2>");
                out.println("<a href='index.html'>Go Home</a>");
            } else {
                out.println("<h2>❌ Registration Failed</h2>");
            }

            con.close();

        } catch (Exception e) {
            out.println("<h3>❌ ERROR: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}