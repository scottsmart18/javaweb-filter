package com.davidniu.filter;

import com.davidniu.util.Constants;

import javax.servlet.Filter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SysFilter implements Filter {
    @Override
    public void init(javax.servlet.FilterConfig filterConfig) {
        System.out.println("SysFilter initialized");
    }

    @Override
    public void doFilter(javax.servlet.ServletRequest request, javax.servlet.ServletResponse response, javax.servlet.FilterChain chain)
            throws java.io.IOException, javax.servlet.ServletException {
        System.out.println("SysFilter doFilter before");
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        Object user = req.getSession().getAttribute(Constants.USER);
        if (user == null) {
            //未登录
            resp.sendRedirect("/error.jsp");
        }
        chain.doFilter(request, response);//让程序继续 否则就停止了
        System.out.println("SysFilter doFilter after");
    }

    @Override
    public void destroy() {
        System.out.println("SysFilter destroyed");
    }
}
