package com.myfitness.servlet;

import com.myfitness.dao.ActionDao;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ActionServlet extends BaseServlet {
    private static final ActionDao actionDao = Storage.ACTION_DAO;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        req.setAttribute("actions", actionDao.list(username));
        req.getRequestDispatcher("actions.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        String name = req.getParameter("name");
        String target = req.getParameter("target");
        String description = req.getParameter("description");
        actionDao.addCustom(username, name, target, description);
        resp.sendRedirect("actions");
    }
}
