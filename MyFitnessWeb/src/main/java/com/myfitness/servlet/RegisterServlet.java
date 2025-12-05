package com.myfitness.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RegisterServlet extends BaseServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        boolean success = Storage.USER_DAO.register(username, password);
        if (success) {
            req.getSession(true).setAttribute("username", username);
            resp.sendRedirect("index.jsp");
        } else {
            req.setAttribute("error", "用户名已存在");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
