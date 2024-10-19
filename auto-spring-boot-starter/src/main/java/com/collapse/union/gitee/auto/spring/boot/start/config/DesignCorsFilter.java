package com.collapse.union.gitee.auto.spring.boot.start.config;

import com.collapse.union.gitee.auto.core.root.utils.SystemConstant;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpHeaders;

import java.io.IOException;

/**
 * 接口跨域处理
 *
 * @author pucong
 */
public class DesignCorsFilter implements Filter {


    @Override
    public void init(FilterConfig filterConfig) {

    }

    @Override
    public void destroy() {

    }

    public void process(HttpServletRequest request, HttpServletResponse response) {
        String value = request.getHeader(HttpHeaders.ORIGIN);
        response.setHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, StringUtils.isBlank(value) ? "*" : value);
        response.setHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, SystemConstant.CONST_STRING_TRUE);
        value = request.getHeader(HttpHeaders.ACCESS_CONTROL_REQUEST_HEADERS);
        if (StringUtils.isNotBlank(value)) {
            response.setHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, value);
        }
        value = request.getHeader(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD);
        response.setHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, StringUtils.isBlank(value) ? "GET,POST,OPTIONS,PUT,DELETE" : value);
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        if (StringUtils.isNotBlank(SystemConstant.JWT_TOKEN)) {
            process(request, (HttpServletResponse) resp);
        }
        chain.doFilter(req, resp);
    }
}