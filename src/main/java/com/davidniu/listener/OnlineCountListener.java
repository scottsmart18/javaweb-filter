package com.davidniu.listener;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSessionListener;
//统计网站在线人数
public class OnlineCountListener implements HttpSessionListener {
    private static int onlineCount = 0;

    public static int getOnlineCount() {
        return onlineCount;
    }

    @Override
    public void sessionCreated(javax.servlet.http.HttpSessionEvent se) {
        /*
        ServletContext ctx = se.getSession().getServletContext();
         onlineCount = (Integer) ctx.getAttribute("onlineCount");
         if (onlineCount == 0) {
             onlineCount++;
             ctx.setAttribute("onlineCount", onlineCount);
         } else {
             onlineCount++;
             ctx.setAttribute("onlineCount", onlineCount);
         }*/
         onlineCount++;
         se.getSession().getServletContext().setAttribute("onlineCount", onlineCount);
         System.out.println("sessionCreated: " + onlineCount);
    }

    @Override
    public void sessionDestroyed(javax.servlet.http.HttpSessionEvent se) {
        if (onlineCount > 0) {
            onlineCount--;
        }
        System.out.println("sessionDestroyed: " + onlineCount);
    }

}
