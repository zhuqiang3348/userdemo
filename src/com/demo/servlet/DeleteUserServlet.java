package com.demo.servlet;

import com.demo.dao.UserDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class DeleteUserServlet extends HttpServlet {
    private UserDAO dao = new UserDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        try {
            dao.delete(id);
            response.sendRedirect("ListUserServlet");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
