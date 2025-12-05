package com.myfitness.servlet;

import com.myfitness.dao.CheckinDao;
import com.myfitness.model.CheckinRecord;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class HistoryServlet extends BaseServlet {
    private static final CheckinDao checkinDao = Storage.CHECKIN_DAO;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        LocalDate to = req.getParameter("to") == null ? LocalDate.now() : LocalDate.parse(req.getParameter("to"));
        LocalDate from = req.getParameter("from") == null ? to.minusDays(30) : LocalDate.parse(req.getParameter("from"));
        List<CheckinRecord> records = checkinDao.findBetween(username, from, to);
        req.setAttribute("records", records);
        req.setAttribute("from", from);
        req.setAttribute("to", to);
        req.getRequestDispatcher("history.jsp").forward(req, resp);
    }
}
