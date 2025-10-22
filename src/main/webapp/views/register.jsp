<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng ký</title>
<!-- Bootstrap CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container d-flex align-items-center justify-content-center"
		style="min-height: 100vh;">
		<div class="col-md-6">
			<div class="card shadow-lg rounded-3">
				<div class="card-header bg-primary text-white text-center">
					<h4>Tạo tài khoản mới</h4>
				</div>
				<div class="card-body p-4">

					<!-- Thông báo lỗi -->
					<c:if test="${not empty error}">
						<div class="alert alert-danger text-center">${error}</div>
					</c:if>


					<!-- Form đăng ký -->
					<form action="${pageContext.request.contextPath}/register"
						method="post">
						<div class="mb-3">
							<label class="form-label">Tên đăng nhập</label> <input
								type="text" class="form-control" name="username" required>
						</div>

						<div class="mb-3">
							<label class="form-label">Mật khẩu</label> <input type="password"
								class="form-control" name="password" required>
						</div>

						<div class="mb-3">
							<label class="form-label">Email</label> <input type="email"
								class="form-control" name="email" required>
						</div>

						<div class="mb-3">
							<label class="form-label">Họ và tên</label> <input type="text"
								class="form-control" name="fullname" required>
						</div>

						<div class="mb-3">
							<label class="form-label">Số điện thoại</label> <input
								type="text" class="form-control" name="phone" required>
						</div>

						<button type="submit" class="btn btn-primary w-100">Tạo
							tài khoản</button>
					</form>

					<div class="text-center mt-3">
						<p>
							Bạn đã có tài khoản? <a
								href="${pageContext.request.contextPath}/login">Đăng nhập</a>
						</p>
					</div>

				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>


