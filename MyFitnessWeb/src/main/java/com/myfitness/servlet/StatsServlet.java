package com.myfitness.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.myfitness.dao.CheckinDao;
import com.myfitness.model.StatsSummary;
import com.myfitness.util.StatsUtil;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class StatsServlet extends BaseServlet {
    private static final CheckinDao checkinDao = Storage.CHECKIN_DAO;
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        StatsSummary summary = StatsUtil.summarize(checkinDao.list(username));
        resp.setContentType("application/json;charset=UTF-8");
        mapper.writeValue(resp.getWriter(), summary);
    }
}
