package Thi_gk.Entities;

public abstract class TaiLieu implements ITaiLieu{
    protected String maTaiLieu;
    protected String tenTaiLieu;
    protected String nhaXuatBan;
    protected int namXuatBan;
    protected int soNgayMuon;

    public TaiLieu(){
        super();
    }
    public TaiLieu(String maTaiLieu, String tenTaiLieu, String nhaXuatBan, int namXuatBan, int soNgayMuon) throws Exception{
        setMaTaiLieu(maTaiLieu);
        setTenTaiLieu(tenTaiLieu);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setSoNgayMuon(soNgayMuon);
    }
    public String getMaTaiLieu() {
        return maTaiLieu;
    }
    public void setMaTaiLieu(String maTaiLieu) throws Exception {
        if(maTaiLieu == null || maTaiLieu.isEmpty())
            throw new Exception("Loi Thieu Ma Tai Lieu");
        this.maTaiLieu = maTaiLieu;
    }
    public String getTenTaiLieu() {
        return tenTaiLieu;
    }
    public void setTenTaiLieu(String tenTaiLieu) throws Exception {
        if(tenTaiLieu == null || tenTaiLieu.isEmpty())
            throw new Exception("Loi Thieu ten Tai Lieu");
        this.tenTaiLieu = tenTaiLieu;
    }
    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }
    public int getNamXuatBan() {
        return namXuatBan;
    }
    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }
    public int getSoNgayMuon() {
        return soNgayMuon;
    }
    public void setSoNgayMuon(int soNgayMuon) throws Exception {
        if(soNgayMuon <= 0)
            throw new Exception("Loi So Ngay Muon Nho Hon Hoac Bang 0");
        this.soNgayMuon = soNgayMuon;
    }
    public abstract double phiMuon();  
    public String toString() {
        return "|" + maTaiLieu + "|" + tenTaiLieu + "|" + nhaXuatBan
                + "|" + namXuatBan + "|" + soNgayMuon + "|";
    }
}
