package top.zjl.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * 跨域过滤器
 */
@Component
public class CorsFilter implements Filter {
    private final List<String> allowedOrigins = Arrays.asList(
            "http://localhost:5173",
            "http://localhost:5174",
            "http://localhost:3000",
            "null"
    );



    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        // 动态设置允许的源
        String origin = httpRequest.getHeader("Origin");
        System.out.println("=== CORS Filter Debug ===");
        System.out.println("请求 Origin: " + origin);
        System.out.println("允许的 Origins: " + allowedOrigins);

        if (origin != null && allowedOrigins.contains(origin)) {
            httpResponse.setHeader("Access-Control-Allow-Origin", origin);
            System.out.println("设置 Access-Control-Allow-Origin: " + origin);
        } else {
            System.out.println("Origin 不在允许列表中或为 null");
        }

        // 设置其他CORS头
        httpResponse.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        httpResponse.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type, token, userId");
        httpResponse.setHeader("Access-Control-Allow-Credentials", "true");
        httpResponse.setHeader("Access-Control-Max-Age", "3600");

        System.out.println("=== CORS 头设置完成 ===");

        // 处理预检请求
        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
            System.out.println("处理 OPTIONS 预检请求");
            httpResponse.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        // 放行请求
        chain.doFilter(request, response);
    }
}