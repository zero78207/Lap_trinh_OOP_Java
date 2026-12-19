package On_tap.Bai3.Entities;


public abstract class NhanVien implements INhanVien {
    protected String maNV;
    protected String hoTen;
    protected String phongBan;
    protected int namSinh;
    public NhanVien(){
        super();
    }
    public NhanVien(String maNV, String hoTen, String phongBan, int namSinh) {
        setMaNV(maNV);
        setHoTen(hoTen);
        setPhongBan(phongBan);
        setNamSinh(namSinh);
    }
    public String getMaNV() {
        return maNV;
    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public String getPhongBan() {
        return phongBan;
    }
    public void setPhongBan(String phongBan) {
        this.phongBan = phongBan;
    }
    public int getNamSinh() {
        return namSinh;
    }
    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }
    @Override
    public String toString() {
        return "|" + maNV + "|" + hoTen + "|" + phongBan + "|" + namSinh + "|";
    }
    public String loaiNhanVien(){
        return "";
    }
    public String xepLoai(){
        String loai;
        if(tinhLuong() >= 15000000)
            loai = "Cao";
        else if(tinhLuong() >= 8000000)
            loai = "Trung binh";
        else
            loai = "Thap";
        return loai;
    }
}
