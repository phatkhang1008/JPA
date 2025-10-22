 <%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Trang chủ</title>
<link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>">
<style>
body {
	font-family: "Segoe UI", Arial, sans-serif;
}

.section {
	margin: 50px auto;
	max-width: 1200px;
}

.section h2 {
	text-align: center;
	font-weight: 600;
	margin-bottom: 15px;
}

.video-grid {
	display: flex;
	flex-wrap: wrap;
	gap: 25px;
	justify-content: center;
	list-style: none;
	padding: 0;
}

.video-item {
	width: 250px;
	border: 1px solid #ddd;
	border-radius: 10px;
	overflow: hidden;
	box-shadow: 0 0 6px rgba(0, 0, 0, 0.15);
	transition: transform 0.2s ease;
}

.video-item:hover {
	transform: scale(1.03);
}

.video-item img {
	width: 100%;
	height: 180px;
	object-fit: cover;
}

.video-info {
	padding: 10px;
}

.video-info h5 {
	margin: 0;
	font-weight: bold;
}

.category-list {
	display: flex;
	flex-wrap: wrap;
	justify-content: center;
	gap: 30px;
	padding: 0;
	list-style: none;
}

.category-item {
	text-align: center;
}

.category-item img {
	width: 150px;
	height: 90px;
	border-radius: 8px;
	object-fit: cover;
	box-shadow: 0 0 6px rgba(0, 0, 0, 0.1);
}
</style>
</head>

<body>

	<!-- Thông báo không có quyền -->
	<c:if test="${param.error == 'permission'}">
		<div style="color: red; text-align: center; margin-top: 20px;">
			<h3> Bạn không có quyền truy cập trang này!</h3>
		</div>
	</c:if>

	<!-- === PHẦN VIDEO NỔI BẬT === -->
	<section class="section">
		<h2>🎬 VIDEO NỔI BẬT</h2>

		<ul class="video-grid">
			<c:forEach items="${videos}" var="p">
				<c:url
					value="/image?fname=videos/${p.poster != null ? p.poster : 'macdinh.png'}"
					var="imgUrl" />

				<li class="video-item"><a
					href="/video/detail?videoId=${p.videoId}"> <img src="${imgUrl}"
						alt="${p.title}">
				</a>
					<div class="video-info">
						<h5>${p.title}</h5>
						<p>Thể loại: Phim  <%-- ${p.category.name} --%></p>
						<p>
							Đã xem: <strong>${p.views}</strong>
						</p>
						<div style="margin-top: 8px;">
							<a href="/shareVideo?videoId=${p.videoId}">Share</a> | <a
								href="/likeVideo?videoId=${p.videoId}&username=${sessionScope.account.username}">
								Like</a>
						</div>
					</div></li>
			</c:forEach>
		</ul>
	</section>

	<!-- === PHẦN DANH MỤC SẢN PHẨM === -->
	<section class="section">
		<h2>📁 DANH MỤC</h2>
		<p style="text-align: center; color: #555;">Nơi cung cấp những
			danh mục theo sản phẩm</p>

		<ul class="category-list">
			<c:forEach var="item" items="${categorys}">
				<c:url var="editURL" value="/product/list">
					<c:param name="CategoryID" value="${item.id}" />
				</c:url>
				<c:url value="/image?fname=category/${item.images}" var="imgUrl" />

				<li class="category-item"><a href="${editURL}&index1=-2"> <img
						src="${imgUrl}" alt="${item.name}">
				</a>
					<div style="margin-top: 8px;">
					
						<%-- <strong>${item.name}</strong><br> <small>${count.get(item)}
							VIDEO</small> --%>
							
					</div></li>
			</c:forEach>
		</ul>
	</section>

</body>
</html>
