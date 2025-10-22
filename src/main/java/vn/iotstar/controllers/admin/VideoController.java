package vn.iotstar.controllers.admin;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;

import vn.iotstar.entity.Video;
import vn.iotstar.service.IVideoService;
import vn.iotstar.service.impl.VideoServiceImpl;
import vn.iotstar.util.Constant;
import vn.iotstar.util.UploadUtils;

@MultipartConfig
@WebServlet(urlPatterns = { "/admin-video", "/admin-video/create", "/admin-video/update", "/admin-video/edit",
		"/admin-video/delete", "/admin-video/reset" })
public class VideoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// đúng service tương ứng
	private IVideoService videoService = new VideoServiceImpl();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String url = request.getRequestURL().toString();
		Video video = null;

		if (url.contains("create")) {
			request.getRequestDispatcher("/views/admin/video/add.jsp").forward(request, response);

		} else if (url.contains("delete")) {
			delete(request, response);
			video = new Video();
			request.setAttribute("video", video);

		} else if (url.contains("edit")) {
			edit(request, response);

		} else if (url.contains("reset")) {
			video = new Video();
			request.setAttribute("video", video);
		}

		findAll(request, response);
		request.setAttribute("tag", "video");
		request.getRequestDispatcher("/views/admin/video/list.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String url = request.getRequestURL().toString();

		if (url.contains("create")) {
			insert(request, response);
		} else if (url.contains("update")) {
			update(request, response);
		} else if (url.contains("delete")) {
			delete(request, response);
		} else if (url.contains("reset")) {
			request.setAttribute("video", new Video());
		}

		findAll(request, response);
		request.getRequestDispatcher("/views/admin/video/list.jsp").forward(request, response);
	}

	protected void insert(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			response.setCharacterEncoding("UTF-8");

			Video video = new Video();
			BeanUtils.populate(video, request.getParameterMap());

			String fileName = video.getVideoId() + " " + System.currentTimeMillis();
			video.setPoster(UploadUtils.processUpload("images", request, Constant.DIR + "\\video\\", fileName));

			videoService.insert(video);
			request.setAttribute("message", "Đã thêm thành công!");

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Error: " + e.getMessage());
		}
	}

	protected void findAll(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			List<Video> list = videoService.findAll();
			request.setAttribute("videos", list);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Error: " + e.getMessage());
		}
	}

	protected void edit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String id = request.getParameter("id");
			Video video = videoService.findById(Integer.parseInt(id));
			request.setAttribute("video", video);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Error: " + e.getMessage());
		}
	}

	protected void delete(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String id = request.getParameter("id");
			videoService.delete(Integer.parseInt(id));
			request.setAttribute("message", "Đã xóa thành công!");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Error: " + e.getMessage());
		}
	}

	protected void update(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			response.setCharacterEncoding("UTF-8");

			Video video = new Video();
			BeanUtils.populate(video, request.getParameterMap());

			Video oldVideo = videoService.findById(video.getVideoId());

			if (request.getPart("images").getSize() == 0) {
				video.setPoster(oldVideo.getPoster());
			} else {
				if (oldVideo.getPoster() != null) {
					String oldFileName = oldVideo.getPoster();
					File oldFile = new File(Constant.DIR + "\\video\\" + oldFileName);
					if (oldFile.exists() && oldFile.delete()) {
						System.out.println("Đã xóa ảnh cũ: " + oldFileName);
					}
				}
				String newFileName = video.getVideoId() + " " + System.currentTimeMillis();
				video.setPoster(UploadUtils.processUpload("images", request, Constant.DIR + "\\video\\", newFileName));
			}

			videoService.update(video);
			request.setAttribute("video", video);
			request.setAttribute("message", "Cập nhật thành công!");

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Error: " + e.getMessage());
		}
	}
}
