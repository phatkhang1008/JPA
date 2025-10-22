<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="page-content-wrapper">
	<div class="page-content">
		<div class="row">
			<div class="col-md-12">
				<div class="portlet box grey-cascade">
					<div class="portlet-title">
						<div class="caption">
							<i class="fa fa-video-camera"></i>Quản lý Video
						</div>
					</div>

					<div class="portlet-body">
						<!-- Thông báo -->
						<c:if test="${not empty message}">
							<div class="alert alert-success">${message}</div>
						</c:if>
						<c:if test="${not empty error}">
							<div class="alert alert-danger">${error}</div>
						</c:if>

						<!-- Form nhập -->
						<form action="#" method="post" enctype="multipart/form-data">
							<div class="form-group">
								<label>Video ID</label>
								<input type="text" class="form-control" name="videoId" value="${video.videoId}" readonly>
							</div>

							<div class="form-group">
								<label>Tiêu đề</label>
								<input type="text" class="form-control" name="title" value="${video.title}">
							</div>

							<div class="form-group">
								<label>Mô tả</label>
								<textarea class="form-control" name="description">${video.description}</textarea>
							</div>

							<div class="form-group">
								<label>Poster</label>
								<c:if test="${not empty video.poster}">
									<c:url value="/image?fname=video/${video.poster}" var="imgUrl"/>
									<img src="${imgUrl}" width="100px" height="100px"><br>
								</c:if>
								<input type="file" name="images" class="form-control">
							</div>

							<div class="form-group">
								<label>Lượt xem</label>
								<input type="number" class="form-control" name="views" value="${video.views}">
							</div>

							<div class="form-check form-check-inline">
								<label>Trạng thái:</label><br>
								<input type="radio" name="active" value="true" ${video.active ? 'checked' : ''}> Kích hoạt
								<input type="radio" name="active" value="false" ${!video.active ? 'checked' : ''}> Ẩn
							</div>

							<hr>

							<button class="btn btn-success" formaction="<c:url value='/admin-video/create'/>">Thêm</button>
							<button class="btn btn-warning" formaction="<c:url value='/admin-video/update'/>">Cập nhật</button>
							<button class="btn btn-danger" formaction="<c:url value='/admin-video/delete'/>">Xóa</button>
							<button class="btn btn-secondary" formaction="<c:url value='/admin-video/reset'/>">Đặt lại</button>
							
							<a href="<c:url value='/admin/home'/>" class="btn btn-info">
							    <i class="fa fa-home"></i> Quay lại Trang chủ
							</a>
						</form>

						<hr>

						<!-- Bảng danh sách -->
						<table class="table table-striped table-bordered table-hover">
							<thead>
								<tr>
									<th>Poster</th>
									<th>Tiêu đề</th>
									<th>Mô tả</th>
									<th>Lượt xem</th>
									<th>Trạng thái</th>
									<th>Danh mục</th>
									<th>Hành động</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="item" items="${videos}">
									<tr>
										<td>
											<c:url value="/image?fname=video/${item.poster}" var="posterUrl"/>
											<img src="${posterUrl}" width="60px" height="60px">
										</td>
										<td>${item.title}</td>
										<td>${item.description}</td>
										<td>${item.views}</td>
										<td>
											<c:if test="${item.active}">
												<span class="label label-success">Hoạt động</span>
											</c:if>
											<c:if test="${!item.active}">
												<span class="label label-warning">Ẩn</span>
											</c:if>
										</td>
										<td>${item.category.name}</td>
										<td>
										    <a href="<c:url value='/admin-video/edit?id=${item.videoId}'/>" 
										       class="btn btn-sm btn-warning">
										        <i class="fa-solid fa-pen"></i> Sửa
										    </a>
										    <a href="<c:url value='/admin-video/delete?id=${item.videoId}'/>" 
										       class="btn btn-sm btn-danger" 
										       onclick="return confirm('Bạn có chắc muốn xoá video này?');">
										        <i class="fa-solid fa-trash"></i> Xoá
										    </a>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>

					</div>
				</div>
			</div>
		</div>
	</div>
</div>
