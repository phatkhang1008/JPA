<%@ page language="java" contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Admin Home</title>
    <style>
        body {
            background-color: #f8f9fa;
        }
        .admin-header {
            background: #343a40;
            color: #fff;
            padding: 20px;
            text-align: center;
        }
        .admin-header h1 {
            margin: 0;
            font-size: 26px;
            font-weight: 600;
        }
        .card {
            border-radius: 12px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            transition: transform 0.2s ease;
        }
        .card:hover {
            transform: translateY(-5px);
        }
    </style>
</head>
<body>

    <!-- HEADER -->
    <header class="admin-header d-flex justify-content-between align-items-center px-4 py-3 bg-dark text-white">
	    <h1 class="h4 mb-0">Trang Quản Trị</h1>
	    <div>
	        Xin chào, <strong>${sessionScope.account.username}</strong> |
	        <a href="<c:url value='/logout'/>" 
	           class="btn btn-sm btn-danger ms-2">
	            Đăng xuất
	        </a>
	    </div>
	</header>

    <!-- MAIN CONTENT -->
    <div class="container my-5">
        <div class="row justify-content-center g-4">

            <!-- Card quản lý video -->
            <div class="col-md-5">
                <div class="card h-100">
                    <div class="card-body text-center">
                        <h4 class="card-title">🎬 Quản Lý Video</h4>
                        <p class="card-text text-muted">Thêm, sửa, xóa và quản lý toàn bộ video.</p>
                        <a href="<c:url value='/admin-video'/>" class="btn btn-primary">Đi tới Video</a>
                    </div>
                </div>
            </div>

            <!-- Card quản lý danh mục -->
            <div class="col-md-5">
                <div class="card h-100">
                    <div class="card-body text-center">
                        <h4 class="card-title">📂 Quản Lý Danh Mục</h4>
                        <p class="card-text text-muted">Tổ chức, thêm và chỉnh sửa các danh mục.</p>
                        <a href="<c:url value='/admin-category'/>" class="btn btn-success">Đi tới Danh Mục</a>
                    </div>
                </div>
            </div>

        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
