package com.davidniu.servlet;

import com.davidniu.util.Constants;

import javax.servlet.http.HttpServlet;

public class LoginoutServlet extends HttpServlet {
    @Override
    public void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        Object user = req.getSession().getAttribute(Constants.USER);
        if (user != null) {
            req.getSession().removeAttribute(Constants.USER);
            resp.sendRedirect("/login.jsp");
        } else {
            resp.sendRedirect("/login.jsp");
        }

    }

    @Override
    public void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        doGet(req, resp);
    }
}
