package On_tap.Bai4.Entities;

public class Tivi extends SanPham{
    private double kichThuoc;
    private String loaiManHinh;

    public Tivi(){
        super();
    }

    public Tivi(String iD, String tenSP, String hangSX, double donGia, int soLuong, double kichThuoc,
            String loaiManHinh) {
        super(iD, tenSP, hangSX, donGia, soLuong);
        setKichThuoc(kichThuoc);
        setLoaiManHinh(loaiManHinh);
    }

    public double getKichThuoc() {
        return kichThuoc;
    }

    public void setKichThuoc(double kichThuoc) throws IllegalArgumentException {
        if (kichThuoc <= 0) {
            throw new IllegalArgumentException("Kích thước phải là số dương");
        }
        this.kichThuoc = kichThuoc;
    }

    public String getLoaiManHinh() {
        return loaiManHinh;
    }

    public void setLoaiManHinh(String loaiManHinh) throws IllegalArgumentException {
        if (loaiManHinh == null || loaiManHinh.trim().isEmpty()) {
            throw new IllegalArgumentException("Loại màn hình không được để trống");
        }
        this.loaiManHinh = loaiManHinh;
    }

    @Override
    public String toString() {
        return loaiSanPham() + super.toString() + kichThuoc + "|" + loaiManHinh + "|" + giaBan();
    }

    @Override
    public double giaBan() {
        double gia = donGia;
        if(kichThuoc >= 55)
            gia = gia - gia * 0.1;
        return gia;
    }
    @Override
    public String loaiSanPham() {
        return "TV";
    }
}
