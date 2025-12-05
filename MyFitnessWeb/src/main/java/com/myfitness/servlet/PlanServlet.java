package com.myfitness.servlet;

import com.myfitness.dao.PlanDao;
import com.myfitness.model.Plan;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PlanServlet extends BaseServlet {
    private static final PlanDao planDao = Storage.PLAN_DAO;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        String idParam = req.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            Plan plan = planDao.find(username, id);
            req.setAttribute("plan", plan);
            req.getRequestDispatcher("plan_edit.jsp").forward(req, resp);
        } else {
            List<Plan> plans = planDao.list(username);
            req.setAttribute("plans", plans);
            req.getRequestDispatcher("plans.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = requireLogin(req);
        if (username == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            planDao.delete(username, id);
            resp.sendRedirect("plans");
            return;
        }
        int id = 0;
        String idParam = req.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            id = Integer.parseInt(idParam);
        }
        String actionsText = req.getParameter("actions");
        List<String> actions = actionsText == null ? Collections.emptyList() : Arrays.stream(actionsText.split("\\n"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        if (title == null || title.trim().isEmpty()) {
            Plan planWithInput = new Plan(id, title == null ? "" : title, description == null ? "" : description);
            planWithInput.setActions(actions);
            req.setAttribute("error", "计划名称不能为空");
            req.setAttribute("plan", planWithInput);
            req.getRequestDispatcher("plan_edit.jsp").forward(req, resp);
            return;
        }
        Plan plan = new Plan(id, title.trim(), description == null ? "" : description.trim());
        plan.setActions(actions);
        planDao.save(username, plan);
        resp.sendRedirect("plans");
    }
}
