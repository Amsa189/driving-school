package com.school.drivingschool.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
@Slf4j
public class AuditFilter implements Filter {


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        log.info("Calling Request url:: {}",request.getRequestURI());
        filterChain.doFilter(servletRequest, servletResponse);
        log.info("Response from url: {}, response:{}", ((HttpServletRequest) servletRequest).getRequestURI(), servletResponse.getOutputStream().toString());
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
