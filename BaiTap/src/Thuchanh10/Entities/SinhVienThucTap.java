package Thuchanh10.Entities;

import java.time.LocalDate;

public class SinhVienThucTap extends UngVien{
    private String chuyenNganh;
    private int hocKy;
    private String truongDangHoc;
    private LocalDate ngayDuKienTotNghiep;
    public SinhVienThucTap() {
        super();
    }
    public SinhVienThucTap(String iD, String hoTen, String diaChi, LocalDate ngaySinh, String queQuan, String soDienThoai,
            String email, String chuyenNganh, int hocKy, String truongDangHoc, LocalDate ngayDuKienTotNghiep) {
        super(iD, hoTen, diaChi, ngaySinh, queQuan, soDienThoai, email);
        this.chuyenNganh = chuyenNganh;
        this.hocKy = hocKy;
        this.truongDangHoc = truongDangHoc;
        this.ngayDuKienTotNghiep = ngayDuKienTotNghiep;
    }
    public String getChuyenNganh() {
        return chuyenNganh;
    }
    public int getHocKy() {
        return hocKy;
    }
    public String getTruongDangHoc() {
        return truongDangHoc;
    }
    public LocalDate getNgayDuKienTotNghiep() {
        return ngayDuKienTotNghiep;
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + chuyenNganh + "|" + hocKy + "|" + truongDangHoc + "|" + ngayDuKienTotNghiep;
    }
    @Override
    public String PhanLoai() {
        // TODO Auto-generated method stub
        return "INTERN";
    }
}
