package Thuchanh10.Entities;

import java.time.LocalDate;

public class UngVien implements IUngVien{
    protected String iD;
    protected String hoTen;
    protected String diaChi;
    protected LocalDate ngaySinh;
    protected String queQuan;
    protected String soDienThoai;
    protected String email;

    public UngVien(){
        super();
    }
    public UngVien(String iD, String hoTen, String diaChi, LocalDate ngaySinh, String queQuan, String soDienThoai, String email) {
        this.iD = iD;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
        this.soDienThoai = soDienThoai;
        this.email = email;
    }
    public String getiD() {
        return iD;
    }
    public void setiD(String iD) {
        this.iD = iD;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    public String getDiaChi() {
        return diaChi;
    }
    public LocalDate getNgaySinh() {
        return ngaySinh;
    }
    public String getQueQuan() {
        return queQuan;
    }
    public String getSoDienThoai() {
        return soDienThoai;
    }
    public String getEmail() {
        return email;
    }
    @Override
    public String toString() {
        return "|" + iD + "|" + hoTen + "|" + ngaySinh + "|" + queQuan
                + "|" + soDienThoai + "|" + email + "|";
    }
    @Override
    public String PhanLoai() {
        return "";
    }
    
}