package com.davidniu.filter;

import javax.servlet.Filter;

public class CharacterEncodingFilter implements Filter {
    private String encoding = "UTF-8";

    @Override
    public void init(javax.servlet.FilterConfig filterConfig) {
        System.out.println("CharacterEncodingFilter initialized with encoding: " + encoding);
    }

    @Override
    public void doFilter(javax.servlet.ServletRequest request, javax.servlet.ServletResponse response, javax.servlet.FilterChain chain)
            throws java.io.IOException, javax.servlet.ServletException {
        request.setCharacterEncoding(encoding);
        response.setCharacterEncoding(encoding);
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("CharacterEncodingFilter destroyed");
    }
}
