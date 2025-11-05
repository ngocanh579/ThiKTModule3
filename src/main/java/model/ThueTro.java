package model;

import java.time.LocalDate;

public class ThueTro {
    private int id;
    private String tenNguoiThue;
    private String sdt;
    private LocalDate ngayBatDau;
    private String tenHinhThuc;
    private int hinhThucId;
    private String ghiChu;


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTenNguoiThue() { return tenNguoiThue; }
    public void setTenNguoiThue(String tenNguoiThue) { this.tenNguoiThue = tenNguoiThue; }

    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }

    public LocalDate getNgayBatDau() { return ngayBatDau; }
    public void setNgayBatDau(LocalDate ngayBatDau) { this.ngayBatDau = ngayBatDau; }

    public String getTenHinhThuc() { return tenHinhThuc; }
    public void setTenHinhThuc(String tenHinhThuc) { this.tenHinhThuc = tenHinhThuc; }

    public int getHinhThucId() { return hinhThucId; }
    public void setHinhThucId(int hinhThucId) { this.hinhThucId = hinhThucId; }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
}
