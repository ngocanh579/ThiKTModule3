CREATE DATABASE ql_thue_tro;
USE ql_thue_tro;

CREATE TABLE hinh_thuc_thanh_toan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  ten_nv VARCHAR(50) NOT NULL
);

CREATE TABLE thue_tro (
  id INT AUTO_INCREMENT PRIMARY KEY,
  ten_nguoi_thue VARCHAR(100) NOT NULL,
  so_dien_thoai VARCHAR(15) NOT NULL,
  ngay_bat_dau DATE NOT NULL,
  hinh_thuc_id INT NOT NULL,
  ghi_chu VARCHAR(200),
  CONSTRAINT fk_ht FOREIGN KEY (hinh_thuc_id) REFERENCES hinh_thuc_thanh_toan(id)
);

TRUNCATE thue_tro;
TRUNCATE hinh_thuc_thanh_toan;

INSERT INTO hinh_thuc_thanh_toan (ten_nv) VALUES
('Theo tháng'),
('Theo quý'),
('Theo năm')
;

INSERT INTO thue_tro (ten_nguoi_thue, so_dien_thoai, ngay_bat_dau, hinh_thuc_id, ghi_chu)
VALUES
('Nguyen Van A', '0912345678', '2025-02-01', 1, 'Phòng tầng 1'),
('Tran Thi B', '0911222333', '2025-02-05', 2, 'Ưu tiên chuyển khoản'),
('Le Van C', '0903456789', '2025-02-10', 3, 'Giữ xe 1 chỗ');
