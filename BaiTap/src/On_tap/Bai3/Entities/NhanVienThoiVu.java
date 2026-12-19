package On_tap.Bai3.Entities;

public class NhanVienThoiVu extends NhanVien{
    private double soGioLam;
    private double donGiaGio;

    public NhanVienThoiVu() {
        super();
    }

    public NhanVienThoiVu(String maNV, String hoTen, String phongBan, int namSinh, double soGioLam, double donGiaGio) {
        super(maNV, hoTen, phongBan, namSinh);
        setSoGioLam(soGioLam);
        setDonGiaGio(donGiaGio);
    }

    public double getSoGioLam() {
        return soGioLam;
    }

    public void setSoGioLam(double soGioLam) {
        this.soGioLam = soGioLam;
    }

    public double getDonGiaGio() {
        return donGiaGio;
    }

    public void setDonGiaGio(double donGiaGio) {
        this.donGiaGio = donGiaGio;
    }

    @Override
    public double tinhLuong() {
        double luong = 0;
        if(soGioLam <= 160){
            luong += soGioLam * donGiaGio;
        }else{
            luong = 160 * donGiaGio + (soGioLam - 160) * donGiaGio * 1.5;
        }return luong;
    }
    @Override
    public String loaiNhanVien() {
        return "TV";
    }
    @Override
    public String toString() {
        return loaiNhanVien() + super.toString() + tinhLuong();
    }
}
