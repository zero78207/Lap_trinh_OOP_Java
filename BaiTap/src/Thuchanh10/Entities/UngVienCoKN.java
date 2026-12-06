package Thuchanh10.Entities;

import java.time.LocalDate;

public class UngVienCoKN extends UngVien{
    private int soNamKinhNghiem;
    private String kiNangChuyenMon;
    private String noiLamViecGanNhat;

    public UngVienCoKN(){
        super();
    }

    public UngVienCoKN(String iD, String hoTen, String diaChi, LocalDate ngaySinh, String queQuan, String soDienThoai, String email,
            int soNamKinhNghiem, String kiNangChuyenMon, String noiLamViecGanNhat) {
        super(iD, hoTen, diaChi, ngaySinh, queQuan, soDienThoai, email);
        this.soNamKinhNghiem = soNamKinhNghiem;
        this.kiNangChuyenMon = kiNangChuyenMon;
        this.noiLamViecGanNhat = noiLamViecGanNhat;
    }

    public int getSoNamKinhNghiem() {
        return soNamKinhNghiem;
    }

    public String getKiNangChuyenMon() {
        return kiNangChuyenMon;
    }

    public String getNoiLamViecGanNhat() {
        return noiLamViecGanNhat;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + soNamKinhNghiem + "|" + kiNangChuyenMon + "|" + noiLamViecGanNhat;
    }
    @Override
    public String PhanLoai() {
        return "EXPERIENCE";
    }
}
