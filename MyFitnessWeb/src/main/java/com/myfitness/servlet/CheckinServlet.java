package com.myfitness.servlet;

import com.myfitness.dao.CheckinDao;
import com.myfitness.model.CheckinRecord;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

public class CheckinServlet extends BaseServlet {
    private static final CheckinDao checkinDao = Storage.CHECKIN_DAO;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        req.setAttribute("actions", Storage.ACTION_DAO.list(username));
        req.getRequestDispatcher("checkin.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        LocalDate date = parseDateOrDefault(req.getParameter("date"));
        CheckinRecord record = new CheckinRecord(date);
        String[] names = req.getParameterValues("actionName");
        String[] sets = req.getParameterValues("sets");
        String[] reps = req.getParameterValues("reps");
        String[] weights = req.getParameterValues("weight");
        if (names != null && sets != null && reps != null && weights != null) {
            for (int i = 0; i < names.length; i++) {
                String name = names[i];
                if (name == null || name.trim().isEmpty()) {
                    continue;
                }
                try {
                    int s = Integer.parseInt(sets[i]);
                    int r = Integer.parseInt(reps[i]);
                    double w = Double.parseDouble(weights[i]);
                    record.getPerformedActions().add(new CheckinRecord.PerformedAction(name, s, r, w));
                } catch (NumberFormatException e) {
                    setErrorAndReturn(req, resp, "动作的组数/次数/重量需要是数字");
                    return;
                }
            }
        }

        try {
            int minutes = Integer.parseInt(req.getParameter("minutes"));
            record.setTotalMinutes(minutes);
        } catch (NumberFormatException e) {
            setErrorAndReturn(req, resp, "训练时长需要是数字");
            return;
        }

        if (record.getPerformedActions().isEmpty()) {
            setErrorAndReturn(req, resp, "请至少添加一个动作记录");
            return;
        }

        checkinDao.save(username, record);
        resp.sendRedirect("history");
    }

    private LocalDate parseDateOrDefault(String value) {
        try {
            return LocalDate.parse(value);
        } catch (Exception e) {
            return LocalDate.now();
        }
    }

    private void setErrorAndReturn(HttpServletRequest req, HttpServletResponse resp, String message) throws ServletException, IOException {
        req.setAttribute("error", message);
        req.setAttribute("actions", Storage.ACTION_DAO.list(requireLogin(req)));
        req.getRequestDispatcher("checkin.jsp").forward(req, resp);
    }
}
