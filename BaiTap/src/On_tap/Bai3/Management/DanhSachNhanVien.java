package On_tap.Bai3.Management;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import On_tap.Bai3.Entities.*;

public class DanhSachNhanVien{
    private ArrayList<NhanVien> list;

    public DanhSachNhanVien(){
        list = new ArrayList<NhanVien>();
    }

    public void them(NhanVien nv){
        for(NhanVien a:list){
            if(a.getMaNV().equals(nv.getMaNV())){
                System.out.println("Nhan Vien Da Ton Tai!");
                return;
            }
        }list.add(nv);
    }
    public void lietKe(){
        for(NhanVien nv:list){
            System.out.println(nv);
        }
    }
    public void docFile(String tenFile) throws IOException{
        FileInputStream fi = new FileInputStream(tenFile);
        DataInputStream di = new DataInputStream(fi);
        String s; int dong = 0;
        while((s = di.readLine()) != null){
            dong++;
            if(s.isBlank()) continue;
            try{
                StringTokenizer st = new StringTokenizer(s, ";");
                String phanLoai = st.nextToken();
                String maNV = st.nextToken();
                String hoTen = st.nextToken();
                String phongBan = st.nextToken();
                int namSinh = Integer.parseInt(st.nextToken());
                NhanVien nv;
                if(phanLoai.equals("CT")){
                    double luongCoBan = Double.parseDouble(st.nextToken());
                    double heSoLuong = Double.parseDouble(st.nextToken());
                    int soNamCongTac = Integer.parseInt(st.nextToken());
                    nv = new NhanVienChinhThuc(maNV, hoTen, phongBan, namSinh, luongCoBan, heSoLuong, soNamCongTac);
                }else if(phanLoai.equals("TV")){
                    double soGioLam = Double.parseDouble(st.nextToken());
                    double donGiaGio = Double.parseDouble(st.nextToken());
                    nv = new NhanVienThoiVu(maNV, hoTen, phongBan, namSinh, soGioLam, donGiaGio);
                }else throw new ClassNotFoundException("Loai Nhan Vien Khong Hop Le");
                them(nv);
            }catch(Exception e){
                System.out.println("Loi dong " + dong + ": " + e.getMessage());
            }
        }
    }
    public void ThemDB() throws SQLException{
        Connection conn = DBConnection.getConnection();
        String sql = "insert into nhanvien (MaNV, hoTen, phongban, namsinh, loai) values(?, ?, ?, ?, ?)";
        PreparedStatement stm = conn.prepareStatement(sql);
        for(NhanVien nv:list){
            stm.setString(1, nv.getMaNV());
            stm.setString(2, nv.getHoTen());
            stm.setString(3, nv.getPhongBan());
            stm.setInt(4, nv.getNamSinh());
            stm.setString(5, nv.loaiNhanVien());
            stm.executeUpdate();
            if(nv instanceof NhanVienChinhThuc && nv.loaiNhanVien().equals("CT")){
                String sqlCT = "insert into nhanvienchinhthuc(MaNV, luongcoban, hesoluong, sonamcongtac) values(?, ?, ?, ?)";
                PreparedStatement stmCT = conn.prepareStatement(sqlCT);
                NhanVienChinhThuc nvCT = (NhanVienChinhThuc)nv;
                stmCT.setString(1, nvCT.getMaNV());
                stmCT.setDouble(2, nvCT.getLuongCoBan());
                stmCT.setDouble(3, nvCT.getHeSoLuong());
                stmCT.setInt(4, nvCT.getSoNamCongTac());
                stmCT.executeUpdate();
            }else if(nv instanceof NhanVienThoiVu && nv.loaiNhanVien().equals("TV")){
                String sqlTV = "insert into nhanvienthoivu(MaNV, sogiolam, dongiagio) values(?, ?, ?)";
                PreparedStatement stmTV = conn.prepareStatement(sqlTV);
                NhanVienThoiVu nvTV = (NhanVienThoiVu)nv;
                stmTV.setString(1, nv.getMaNV());
                stmTV.setDouble(2, nvTV.getSoGioLam());
                stmTV.setDouble(3, nvTV.getDonGiaGio());
                stmTV.executeUpdate();
            }
        }
    }
    public void CapNhatDB() throws SQLException{
        String sql = "update nhanvien set phongban = ? where manv = ?";
        try(Connection conn = DBConnection.getConnection();){
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, "Ung pho khan cap");
            stm.setString(2, "nv01");
            int row = stm.executeUpdate();
            System.out.println("Da cap nhat " + row + " dong");
        }catch(SQLException e){
            e.printStackTrace();;
        }
    }
    public void xoaDB() throws SQLException{
        String sql = "delete from nhanvien where manv = ?";
        try(Connection conn = DBConnection.getConnection();){
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, "nv01");
            int row = stm.executeUpdate();
            System.out.println("Da cap nhat " + row + " dong");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void sapXep(){
        list.sort(Comparator.comparingDouble(NhanVien::tinhLuong).reversed().thenComparing(NhanVien::getHoTen));
    }
    public void Loc(String phongBan){
        list.stream().filter(nv -> nv.getPhongBan().equalsIgnoreCase(phongBan)).collect(Collectors.toList());
    }
    public double timLuongCaoNhat(){
        return list.stream().max(Comparator.comparingDouble(NhanVien::tinhLuong)).map(NhanVien::tinhLuong).orElse(0.0);
    }
    public double tinhTongLuong(Class<? extends NhanVien> loai){
        return list.stream().filter(loai::isInstance).mapToDouble(NhanVien::tinhLuong).sum();
    }
    public Map<String, Double> tinhTongLuongTheoPhongBan(){
        return list.stream().collect(Collectors.groupingBy(NhanVien::getPhongBan, Collectors.summingDouble(NhanVien::tinhLuong)));
    }
    public List<String> danhSachTenNhanVienLuongCao(){
        List<String> kq = list.stream()
                .filter(nv -> nv.xepLoai().equals("Cao"))
                .map(nv -> nv.getHoTen().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        kq.forEach(System.out::println);
        return kq;
    }
    public List<String> danhSachNhanVienIt(){
        return list.stream().filter(nv -> nv.getPhongBan().equalsIgnoreCase("IT")).map(NhanVien::getHoTen).collect(Collectors.toList());
    }
    public void sapXepNamSinh(){
        list.sort(Comparator.comparingInt(NhanVien::getNamSinh).reversed().thenComparing(NhanVien::getHoTen));
    }
    public void xoa(){
        list.removeIf(nv -> nv instanceof NhanVienThoiVu tv && tv.getSoGioLam() < 110);
    }
    public long dem(){
        return list.stream().filter(nv -> nv.tinhLuong() > 10_000_000).count();
    }
    public List<String> danhSachNhanVienSau2000(){
        return list.stream().filter(nv -> nv.getNamSinh() > 2000).map(NhanVien::getMaNV).collect(Collectors.toList());
    }
    public double tongLuongToanCongTy(Class<? extends NhanVien>loai){
        return list.stream().filter(loai::isInstance).mapToDouble(NhanVien::tinhLuong).sum();
    }
    public double luongTrungBinhTV(){
        return list.stream().filter(nv -> nv instanceof NhanVienThoiVu tv).collect(Collectors.averagingDouble(NhanVien::tinhLuong));
    }
    public String noiTen(){
        return list.stream().filter(nv -> nv.getPhongBan().equalsIgnoreCase("IT")).map(NhanVien::getHoTen).collect(Collectors.joining(","));
    }
    public List<NhanVien> nhanVienLuongCaoNhat(){
        return list.stream().sorted(Comparator.comparingDouble(NhanVien::tinhLuong).reversed()).limit(3).collect(Collectors.toList());
    }
    public Optional<NhanVien> nhanVienLuongCaoThuHai(){
        return list.stream().sorted(Comparator.comparingDouble(NhanVien::tinhLuong).reversed()).skip(1).findFirst();
    }
}
