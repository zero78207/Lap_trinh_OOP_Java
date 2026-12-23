package On_tap.Bai4.Entities;

public class TuLanh extends SanPham{
    private double dungTich;
    private String congNghe;

    public TuLanh(){
        super();
    }

    public TuLanh(String iD, String tenSP, String hangSX, double donGia, int soLuong, double dungTich,
            String congNghe) {
        super(iD, tenSP, hangSX, donGia, soLuong);
        setDungTich(dungTich);
        setCongNghe(congNghe);
    }

    public double getDungTich() {
        return dungTich;
    }

    public void setDungTich(double dungTich) throws IllegalArgumentException {
        if (dungTich <= 0) {
            throw new IllegalArgumentException("Dung tich phai la so duong");
        }
        this.dungTich = dungTich;
    }

    public String getCongNghe() {
        return congNghe;
    }

    public void setCongNghe(String congNghe) throws IllegalArgumentException {
        if (congNghe == null || congNghe.trim().isEmpty()) {
            throw new IllegalArgumentException("Cong nghe khong duoc de trong");
        }
        this.congNghe = congNghe;
    }

    @Override
    public String toString() {
        return loaiSanPham() + super.toString() + dungTich + "|" + congNghe + "|" + giaBan();
    }
    @Override
    public double giaBan() {
        return donGia + 300000;
    }
    @Override
    public String loaiSanPham() {
        return "TL";
    }
}
