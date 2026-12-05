package Thi_gk.Entities;

public class TapChi extends TaiLieu{
    private int soPhatHanh;

    public TapChi(){
        super();
    }
    public TapChi(String maTaiLieu, String tenTaiLieu, String nhaXuatBan, int namXuatBan, int soNgayMuon, int soPhatHanh) throws Exception{
        super(maTaiLieu, tenTaiLieu, nhaXuatBan, namXuatBan, soNgayMuon);
        setSoPhatHanh(soPhatHanh);
    }
    public int getSoPhatHanh() {
        return soPhatHanh;
    }
    public void setSoPhatHanh(int soPhatHanh) throws Exception {
        if(soPhatHanh <= 0)
            throw new Exception("So Phat Hanh Phai Nho Hon Hoac Bang 0");
        this.soPhatHanh = soPhatHanh;
    }
    @Override
    public String toString() {
        return PhanLoai() + super.toString() + getSoPhatHanh() + phiMuon();
    }
    @Override
    public double phiMuon() {
        double phiMuon = 2000 * soNgayMuon;
        if(soNgayMuon >= 7){
            phiMuon = phiMuon - phiMuon * 0.2;
        }return phiMuon;
    }
    @Override
    public String PhanLoai() {
        return "TAPCHI";
    }
}
