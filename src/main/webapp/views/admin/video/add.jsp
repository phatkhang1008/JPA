<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="page-content-wrapper">
	<div class="page-content">
		<div class="row">
			<div class="col-md-12">
				<div class="panel panel-default">
					<div class="panel-heading">Thêm video</div>
					<div class="panel-body">
						<div class="row">
							<div class="col-md-6">
								<h3>Thông tin video:</h3>

								<c:url value="/admin-video/create" var="createUrl" />

								<form role="form" action="${createUrl}" method="post"
									enctype="multipart/form-data">

									<div class="form-group">
										<label>Tiêu đề video:</label>
										<input type="text" class="form-control" name="title"
											placeholder="Nhập tiêu đề..." required />
									</div>

									<div class="form-group">
										<label>Mô tả:</label>
										<textarea class="form-control" name="description" rows="4"
											placeholder="Nhập mô tả chi tiết..."></textarea>
									</div>

									<div class="form-group">
										<label>Poster (ảnh đại diện):</label>
										<input type="file" class="form-control" name="images"
											accept="image/*" required />
									</div>

									<div class="form-group">
										<label>Lượt xem ban đầu:</label>
										<input type="number" class="form-control" name="views"
											value="0" min="0" />
									</div>

									<div class="form-group">
										<label>Trạng thái hoạt động:</label>
										<select class="form-control" name="active">
											<option value="true">Hoạt động</option>
											<option value="false">Tạm ẩn</option>
										</select>
									</div>

									<div class="form-group">
										<label>Danh mục:</label>
										<select class="form-control" name="category.categoryId" required>
											<c:forEach var="cate" items="${categorys}">
												<option value="${cate.id}">${cate.name}</option>
											</c:forEach>
										</select>
									</div>

									<button type="submit" class="btn btn-success">Thêm mới</button>
									<button type="reset" class="btn btn-primary">Thoát</button>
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
