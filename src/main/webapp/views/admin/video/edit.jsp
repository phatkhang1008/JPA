<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="page-content-wrapper">
	<div class="page-content">
		<div class="row">
			<div class="col-md-12">
				<div class="panel panel-default">
					<div class="panel-heading">Chỉnh sửa video</div>
					<div class="panel-body">
						<div class="row">
							<div class="col-md-6">
								<h3>Thông tin video:</h3>

								<c:url value="/admin-video/update" var="updateUrl" />

								<form role="form" action="${updateUrl}" method="post"
									enctype="multipart/form-data">
									
									<!-- ID ẩn -->
									<input type="hidden" name="videoId" value="${video.videoId}" />

									<div class="form-group">
										<label>Tiêu đề video:</label>
										<input type="text" class="form-control" name="title"
											value="${video.title}" required />
									</div>

									<div class="form-group">
										<label>Mô tả:</label>
										<textarea class="form-control" name="description" rows="4"
											placeholder="Nhập mô tả...">${video.description}</textarea>
									</div>

									<div class="form-group">
										<c:url value="/image?fname=${video.poster}" var="imgUrl" />
										<img class="img-responsive" width="150px" src="${imgUrl}" alt="Poster">
										<label>Thay đổi poster:</label>
										<input type="file" name="images" class="form-control" />
									</div>

									<div class="form-group">
										<label>Lượt xem:</label>
										<input type="number" class="form-control" name="views"
											value="${video.views}" min="0" />
									</div>

									<div class="form-group">
										<label>Trạng thái:</label>
										<select class="form-control" name="active">
											<option value="true" ${video.active ? "selected" : ""}>Hoạt động</option>
											<option value="false" ${!video.active ? "selected" : ""}>Tạm ẩn</option>
										</select>
									</div>

									<div class="form-group">
										<label>Danh mục:</label>
										<select class="form-control" name="category.categoryId">
											<c:forEach var="cate" items="${categorys}">
												<option value="${cate.id}" 
													${video.category.categoryId == cate.id ? "selected" : ""}>
													${cate.name}
												</option>
											</c:forEach>
										</select>
									</div>

									<button type="submit" class="btn btn-success">Cập nhật</button>
									<a href="${pageContext.request.contextPath}/admin-video/reset" class="btn btn-primary">Thoát</a>
								</form>
							</div>
						</div>
					</div>
				</div>
				<!-- End Form Elements -->
			</div>
		</div>
	</div>
</div>
