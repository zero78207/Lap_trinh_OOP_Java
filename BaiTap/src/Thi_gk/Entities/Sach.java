package Thi_gk.Entities;

public class Sach extends TaiLieu{
    private String tenTacGia;
    private double giaBia;

    public Sach(){
        super();
    }
    public Sach(String maTaiLieu, String tenTaiLieu, String nhaXuatBan, int namXuatBan, int soNgayMuon, String tenTacGia, double giaBia) throws Exception{
        super(maTaiLieu, tenTaiLieu, nhaXuatBan, namXuatBan, soNgayMuon);
        setTenTacGia(tenTacGia);
        setGiaBia(giaBia);
    }
    public String getTenTacGia() {
        return tenTacGia;
    }
    public void setTenTacGia(String tenTacGia) {
        this.tenTacGia = tenTacGia;
    }
    public double getGiaBia() {
        return giaBia;
    }
    public void setGiaBia(double giaBia) throws Exception {
        if(giaBia <= 0)
            throw new Exception("Loi Gia Bia Nho Hon Hoac Bang 0");
        this.giaBia = giaBia;
    }
    @Override
    public String toString() {
        return PhanLoai() + super.toString() + getTenTacGia() + "|" + getGiaBia() + "|" + phiMuon() ;
    }
    @Override
    public double phiMuon() {
        return 0.01 * giaBia * soNgayMuon;
    }
    @Override
    public String PhanLoai() {
        return "SACH";
    }
}
