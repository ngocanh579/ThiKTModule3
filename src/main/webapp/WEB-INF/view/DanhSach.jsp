<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-3">
<h2>Danh sách thuê trọ</h2>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<!-- thêm mới -->
<button type="button" class="btn btn-primary mb-2" data-bs-toggle="modal" data-bs-target="#createModal">
    Tạo mới
</button>

<!-- Xóa nhiều hàng -->
<form method="post" action="${pageContext.request.contextPath}/thue-tro">
    <input type="hidden" name="action" value="delete"/>
    <button type="submit" class="btn btn-danger mb-2">Xóa</button>

    <table class="table table-bordered">
        <thead>
        <tr>
            <th><input type="checkbox" id="selectAll"/></th>
            <th>Mã phòng trọ</th>
            <th>Tên người thuê</th>
            <th>SĐT</th>
            <th>Ngày bắt đầu</th>
            <th>Hình thức thanh toán</th>
            <th>Ghi chú</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="t" items="${list}">
            <tr>
                <td><input type="checkbox" name="ids" value="${t.id}"/></td>
                <td>${t.id}</td>
                <td>${t.tenNguoiThue}</td>
                <td>${t.sdt}</td>
                <td>${t.ngayBatDau}</td>
                <td>${t.tenHinhThuc}</td>
                <td>${t.ghiChu}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</form>

<!-- Tạo mới -->
<div class="modal fade" id="createModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="${pageContext.request.contextPath}/thue-tro">
                <input type="hidden" name="action" value="create"/>
                <div class="modal-header">
                    <h5 class="modal-title">Tạo mới thuê trọ</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-2">
                        <label>Tên người thuê</label>
                        <input type="text" class="form-control" name="tenNguoiThue" required/>
                    </div>
                    <div class="mb-2">
                        <label>Số điện thoại</label>
                        <input type="text" class="form-control" name="sdt" required/>
                    </div>
                    <div class="mb-2">
                        <label>Ngày bắt đầu</label>
                        <input type="date" class="form-control" name="ngayBatDau" required/>
                    </div>
                    <div class="mb-2">
                        <label>Hình thức thanh toán</label>
                        <select class="form-control" name="hinhThucId" required>
                            <option value="1">Theo tháng</option>
                            <option value="2">Theo quý</option>
                            <option value="3">Theo năm</option>
                        </select>
                    </div>
                    <div class="mb-2">
                        <label>Ghi chú</label>
                        <textarea class="form-control" name="ghiChu" maxlength="200"></textarea>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-success">Tạo mới</button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.getElementById('selectAll').addEventListener('change', function () {
        document.querySelectorAll('input[name="ids"]').forEach(cb => cb.checked = this.checked);
    });
</script>
</body>
</html>
