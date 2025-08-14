package com.demo.servlet;

import com.demo.dao.UserDAO;
import com.demo.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class UpdateUserServlet extends HttpServlet {
    private UserDAO dao = new UserDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        User u = new User();
        u.setUser_id(Integer.parseInt(request.getParameter("user_id")));
        u.setUser_name(request.getParameter("user_name"));
        u.setUser_pwd(request.getParameter("user_pwd"));
        u.setUser_phone(request.getParameter("user_phone"));
        u.setUser_age(request.getParameter("user_age"));
        u.setUser_sex(request.getParameter("user_sex"));
        try {
            dao.update(u);
            response.sendRedirect("ListUserServlet");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
