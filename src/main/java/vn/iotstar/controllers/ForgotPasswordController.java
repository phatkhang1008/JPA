package vn.iotstar.controllers;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.User;
import vn.iotstar.service.IUserService;
import vn.iotstar.service.impl.UserServiceImpl;
import vn.iotstar.util.EmailUtils;

@WebServlet("/forgot-password")
public class ForgotPasswordController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IUserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        User user = userService.findByEmail(email);

        if (user == null) {
            req.setAttribute("error", "Email không tồn tại trong hệ thống!");
            req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
            return;
        }

        // Tạo token reset (UUID)
        String token = UUID.randomUUID().toString();
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(5); // token có hiệu lực 15 phút
        userService.saveResetToken(user.getEmail(), token, expiry);

        // Tạo link reset
        String resetLink = req.getRequestURL().toString().replace("forgot-password", "reset-password?token=" + token);

        // Gửi email
        try {
            EmailUtils.sendMail(email, "Đặt lại mật khẩu",
                    "Nhấn vào liên kết để đặt lại mật khẩu (có hiệu lực 5 phút): \n" + resetLink);
            req.setAttribute("message", "Vui lòng kiểm tra email để đặt lại mật khẩu.");
        } catch (Exception e) {
            req.setAttribute("error", "Không gửi được email: " + e.getMessage());
        }

        req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
    }
}
