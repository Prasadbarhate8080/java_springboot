package spring.first.spring.first.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class JwtFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        Cookie[] cookies = req.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("token".equals(cookie.getName())) {
                    try {
                        JwtUtil.validateToken(cookie.getValue());
                        chain.doFilter(request, response);
                        return;
                    } catch (Exception e) {
                        break;
                    }
                }
            }
        }

        HttpServletResponse res =
                (HttpServletResponse) response;

        res.setStatus(401);
        res.getWriter().write("Unauthorized");
    }
}
