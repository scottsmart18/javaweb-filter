package com.davidniu.servlet;

import javax.servlet.http.HttpServlet;
import com.davidniu.util.Constants;

public class LoginServlet extends HttpServlet {
    @Override
    public void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        resp.setContentType("text/html;charset=UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (Constants.USERNAME.equals(username) && Constants.PASSWORD.equals(password)) {
            //登录成功
            req.getSession().setAttribute(Constants.USER, username);
            resp.sendRedirect("/sys/success.jsp");
        } else {
            //登录失败
            //resp.getWriter().write("<h1>登录失败，用户名或密码错误！</h1>");
            //resp.getWriter().write("<a href='/login.jsp'>返回登录页面</a>");
            resp.sendRedirect("/error.jsp");
        }
    }
    @Override
    public void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        doGet(req, resp);
    }
}
