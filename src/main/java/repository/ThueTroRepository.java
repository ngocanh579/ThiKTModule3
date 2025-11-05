package repository;

import model.ThueTro;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ThueTroRepository {

    // Lấy tất cả danh sách thuê trọ
    public List<ThueTro> findAll() {
        List<ThueTro> list = new ArrayList<>();

        String sql = "SELECT tt.id, tt.ten_nguoi_thue, tt.so_dien_thoai, tt.ngay_bat_dau, " +
                "ht.ten_nv AS ten_hinh_thuc, tt.ghi_chu " +
                "FROM thue_tro tt " +
                "JOIN hinh_thuc_thanh_toan ht ON tt.hinh_thuc_id = ht.id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ThueTro t = new ThueTro();
                t.setId(rs.getInt("id"));
                t.setTenNguoiThue(rs.getString("ten_nguoi_thue"));
                t.setSdt(rs.getString("so_dien_thoai"));
                t.setNgayBatDau(rs.getDate("ngay_bat_dau").toLocalDate());
                t.setTenHinhThuc(rs.getString("ten_hinh_thuc"));
                t.setGhiChu(rs.getString("ghi_chu"));

                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Thêm mới thuê trọ
    public void add(ThueTro t) {
        String sql = "INSERT INTO thue_tro (ten_nguoi_thue, so_dien_thoai, ngay_bat_dau, hinh_thuc_id, ghi_chu) VALUES (?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getTenNguoiThue());
            ps.setString(2, t.getSdt());
            ps.setDate(3, Date.valueOf(t.getNgayBatDau()));
            ps.setInt(4, t.getHinhThucId());
            ps.setString(5, t.getGhiChu());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Xóa theo danh sách ID
    public void deleteByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return;

        String placeholders = String.join(",", ids.stream().map(id -> "?").toArray(String[]::new));
        String sql = "DELETE FROM thue_tro WHERE id IN (" + placeholders + ")";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 0; i < ids.size(); i++) {
                ps.setInt(i + 1, ids.get(i));
            }

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
