package com.myfitness.servlet;

import com.myfitness.dao.ActionDao;
import com.myfitness.dao.CheckinDao;
import com.myfitness.dao.PlanDao;
import com.myfitness.dao.UserDao;

public class Storage {
    public static final UserDao USER_DAO = new UserDao();
    public static final PlanDao PLAN_DAO = new PlanDao();
    public static final CheckinDao CHECKIN_DAO = new CheckinDao();
    public static final ActionDao ACTION_DAO = new ActionDao();

    private Storage() {
    }
}
