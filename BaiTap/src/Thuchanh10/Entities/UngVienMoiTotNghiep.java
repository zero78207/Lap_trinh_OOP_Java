package Thuchanh10.Entities;

import java.time.LocalDate;

public class UngVienMoiTotNghiep extends UngVien{
    private LocalDate thoiDiemTotNghiep;
    private String xepLoaiTotNghiep;
    private String truongTotNghiep;
    public UngVienMoiTotNghiep(){
        super();
    }
    public UngVienMoiTotNghiep(String iD, String hoTen, String diaChi, LocalDate ngaySinh, String queQuan, String soDienThoai, String email,
            LocalDate thoiDiemTotNghiep, String xepLoaiTotNghiep, String truongTotNghiep) {
        super(iD, hoTen, diaChi, ngaySinh, queQuan, soDienThoai, email);
        this.thoiDiemTotNghiep = thoiDiemTotNghiep;
        this.xepLoaiTotNghiep = xepLoaiTotNghiep;
        this.truongTotNghiep = truongTotNghiep;
    }
    public LocalDate getThoiDiemTotNghiep() {
        return thoiDiemTotNghiep;
    }
    public String getXepLoaiTotNghiep() {
        return xepLoaiTotNghiep;
    }
    public String getTruongTotNghiep() {
        return truongTotNghiep;
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + thoiDiemTotNghiep + "|" + xepLoaiTotNghiep + "|" + truongTotNghiep;
    }
    @Override
    public String PhanLoai() {
        // TODO Auto-generated method stub
        return "FRESHER";
    }
}
