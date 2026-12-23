package On_tap.Bai4.Entities;

public abstract class SanPham implements ISanPham {
    protected String iD;
    protected String tenSP;
    protected String hangSX;
    protected double donGia;
    protected int soLuong;

    public SanPham(){
        super();
    }
    
    public SanPham(String iD, String tenSP, String hangSX, double donGia, int soLuong) {
        setiD(iD);
        setTenSP(tenSP);
        setHangSX(hangSX);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getiD() {
        return iD;
    }

    public void setiD(String iD) throws IllegalArgumentException {
        if (iD == null || iD.trim().isEmpty()) {
            throw new IllegalArgumentException("ID khong duoc de trong");
        }
        this.iD = iD;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) throws IllegalArgumentException {
        if (tenSP == null || tenSP.trim().isEmpty()) {
            throw new IllegalArgumentException("TTen san pham khong duoc de trong");
        }
        this.tenSP = tenSP;
    }

    public String getHangSX() {
        return hangSX;
    }

    public void setHangSX(String hangSX) throws IllegalArgumentException {
        if (hangSX == null || hangSX.trim().isEmpty()) {
            throw new IllegalArgumentException("Hang san xuat khong duoc de trong");
        }
        this.hangSX = hangSX;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws IllegalArgumentException {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai la so duong");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws IllegalArgumentException {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong phai la so khong am");
        }
        this.soLuong = soLuong;
    }

    @Override
    public String toString() {
        return "|" + iD + "|" + tenSP + "|" + hangSX + "|" + donGia + "|"
                + soLuong + "|";
    }
    @Override
    public String loaiSanPham() {
        return "";
    }
    
    @Override
    public double giaTriTonKho() {
        return giaBan() * soLuong;
    }
    @Override
    public String phanLoai() {
        String loai;
        if(giaBan() >= 12000000)
            loai = "Cao cap";
        else if(giaBan() >= 8000000)
            loai = "Trung binh";
        else
            loai = "Pho Thong";
        return loai;
    }
    
}
