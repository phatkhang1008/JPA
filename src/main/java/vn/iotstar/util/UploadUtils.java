package vn.iotstar.util;

import java.io.*;
import java.nio.file.Paths;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import vn.iotstar.util.Constant;
public class UploadUtils {

	public static String processUpload(String string, HttpServletRequest request, String string2, String fileName) {
		// TODO Auto-generated method stub
		        try {
		            Part filePart = request.getPart(string); // lấy file từ form input
		            if (filePart != null && filePart.getSize() > 0) {
		                // lấy tên file gốc
		                String originalFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

		                // Nếu không truyền fileName thì lấy tên gốc
		                if (fileName == null || fileName.isEmpty()) {
		                    fileName = originalFileName;
		                } else {
		                    // Giữ phần đuôi file (jpg, png, ...)
		                    String extension = "";
		                    int i = originalFileName.lastIndexOf('.');
		                    if (i > 0) {
		                        extension = originalFileName.substring(i);
		                    }
		                    fileName = fileName + extension;
		                }

		                // Tạo thư mục nếu chưa tồn tại
		                File dir = new File (string2);
		                if (!dir.exists()) {
		                    dir.mkdirs();
		                }

		                // Đường dẫn lưu file
		                String filePath = string2 + fileName;

		                try (InputStream input = filePart.getInputStream();
		                     FileOutputStream output = new FileOutputStream(filePath)) {
		                    byte[] buffer = new byte[1024];
		                    int bytesRead;
		                    while ((bytesRead = input.read(buffer)) != -1) {
		                        output.write(buffer, 0, bytesRead);
		                    }
		                }

		                return fileName; // chỉ trả tên file, không trả cả path
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		        return null; // nếu không upload gì
	}

}
