package On_tap.Bai3.Entities;

public class NhanVienChinhThuc extends NhanVien {
    private double luongCoBan;
    private double heSoLuong;
    private int soNamCongTac;

    public NhanVienChinhThuc(){
        super();
    }

    public NhanVienChinhThuc(String maNV, String hoTen, String phongBan, int namSinh, double luongCoBan,
            double heSoLuong, int soNamCongTac) {
        super(maNV, hoTen, phongBan, namSinh);
        setLuongCoBan(luongCoBan);
        setHeSoLuong(heSoLuong);
        setSoNamCongTac(soNamCongTac);
    }
    
    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public double getHeSoLuong() {
        return heSoLuong;
    }

    public void setHeSoLuong(double heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    public int getSoNamCongTac() {
        return soNamCongTac;
    }

    public void setSoNamCongTac(int soNamCongTac) {
        this.soNamCongTac = soNamCongTac;
    }

    @Override
    public double tinhLuong() {
        double luong = luongCoBan * heSoLuong + soNamCongTac * 500000;
        return luong;
    }

    @Override
    public String loaiNhanVien() {
        return "CT";
    }
    @Override
    public String toString() {
        return loaiNhanVien() + super.toString() + tinhLuong();
    }
}
