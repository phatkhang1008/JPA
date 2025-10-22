package vn.iotstar.filter;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import vn.iotstar.entity.User;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String uri = req.getRequestURI();

        //  Cho phép truy cập các trang public 
        if (uri.contains("/login") || uri.contains("/register") || uri.contains("/home") || uri.contains("/forgot-password") || uri.contains("/reset-password"))
        	
         /*    
                || uri.endsWith(".css") || uri.endsWith(".js") 
                || uri.endsWith(".jpg") || uri.endsWith(".png")) */ // 
        {
            chain.doFilter(request, response);
            return;
        }

        // Nếu chưa đăng nhập -> quay về login
        if (session == null || session.getAttribute("account") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Đã đăng nhập thì kiểm tra role
        User user = (User) session.getAttribute("account");
        int role = user.getRole(); // 0 = ADMIN, 1 = USER

        // Nếu là user thường mà cố vào /admin thì chặn
        if (role == 1 && uri.contains("/admin")) {
            resp.sendRedirect(req.getContextPath() + "/home?error=permission");
            return;
        }

        // Admin được vào tất cả
        chain.doFilter(request, response);
    }
}
