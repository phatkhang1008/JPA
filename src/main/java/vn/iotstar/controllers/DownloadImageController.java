package vn.iotstar.controllers;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;
import vn.iotstar.util.Constant;

@SuppressWarnings("serial")

@WebServlet(urlPatterns = "/image") // ?fname=abc.png

public class DownloadImageController extends HttpServlet {
	 private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        String fileName = req.getParameter("fname");

        // Nếu không truyền fname → dùng ảnh mặc định
        if (fileName == null || fileName.trim().isEmpty()) {
            fileName = "default.png";
        }

        File file = new File(Constant.DIR + File.separator + fileName);

        // Nếu file không tồn tại → dùng ảnh mặc định
        if (!file.exists()) {
            file = new File(Constant.DIR + File.separator + "default.png");
        }

        // Xác định contentType theo phần mở rộng file
        String contentType = getServletContext().getMimeType(file.getName());
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        resp.setContentType(contentType);

        // Copy dữ liệu ra output stream
        try (FileInputStream fis = new FileInputStream(file)) {
            IOUtils.copy(fis, resp.getOutputStream());
        }
    }
}