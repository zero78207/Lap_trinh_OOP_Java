package On_tap.Bai4.Managements;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

import On_tap.Bai4.Entities.*;

public class DanhSachSanPham {
    private ArrayList<SanPham> list;

    public DanhSachSanPham(){
        list = new ArrayList<SanPham>();
    }
    public void them(SanPham sp){
        if(list.stream().anyMatch(a -> a.getiD().equals(sp.getiD())))
            System.out.println("San Pham da ton tai");
        list.add(sp);
    }
    public void lietKe(){
        list.stream().forEach(sp -> System.out.println(sp));
    }
    public void docFileObject(String tenFile) throws IOException, ClassNotFoundException{
        FileInputStream fi = new FileInputStream(tenFile);
        ObjectInputStream objFi = new ObjectInputStream(fi);
        while(fi.available() > 0){
            SanPham sp = (SanPham)objFi.readObject();
            them(sp); 
        }objFi.close(); fi.close();
    }
    public void docFile(String tenFile) throws IOException{
        FileInputStream fi = new FileInputStream(tenFile);
        DataInputStream di = new DataInputStream(fi);
        String s; int dong = 0;
        while((s = di.readLine()) != null){
            dong++;
            if(s.isBlank())continue;
            try{
                StringTokenizer st = new StringTokenizer(s, ";");
                String loai = st.nextToken();
                String iD = st.nextToken();
                String ten = st.nextToken();
                String hangSX = st.nextToken();
                double donGia = Double.parseDouble(st.nextToken());
                int soLuong = Integer.parseInt(st.nextToken());
                SanPham sp;
                if(loai.equals("TV")){
                    double kichThuoc = Double.parseDouble(st.nextToken());
                    String loaiManHinh = st.nextToken();
                    sp = new Tivi(iD, ten, hangSX, donGia, soLuong, kichThuoc, loaiManHinh);
                }else if(loai.equals("TL")){
                    double dungTich = Double.parseDouble(st.nextToken());
                    String congNghe = st.nextToken();
                    sp = new TuLanh(iD, ten, hangSX, donGia, soLuong, dungTich, congNghe);
                }else
                    throw new ClassNotFoundException("Loai San Pham Khong Co Trong Danh Sach");
                them(sp);
            }catch(Exception e){
                System.out.println("Loi dong " + dong + ": " + e.getMessage());
            }
        }
    }
    public void themDB() throws SQLException{
        Connection conn = DBConnnection.getConnection();
        String sql = "insert into sanpham(masp, tensp, hangsx, dongia, soluong, loai) values(?, ?, ?, ?, ?, ?)";
        PreparedStatement stm = conn.prepareStatement(sql);
        for(SanPham sp:list){
            stm.setString(1, sp.getiD());
            stm.setString(2, sp.getTenSP());
            stm.setString(3, sp.getHangSX());
            stm.setDouble(4, sp.getDonGia());
            stm.setInt(5, sp.getSoLuong());
            stm.setString(6, sp.loaiSanPham());
            stm.executeUpdate();
            if(sp instanceof Tivi && sp.loaiSanPham() == "TV"){
                String sqlTV = "insert into tivi(masp, kichthuoc, loaimanhinh) values(?, ?, ?)";
                PreparedStatement stmTV = conn.prepareStatement(sqlTV);
                Tivi tv = (Tivi)sp;
                stmTV.setString(1, tv.getiD());
                stmTV.setDouble(2, tv.getKichThuoc());
                stmTV.setString(3, tv.getLoaiManHinh());
                stmTV.executeUpdate();
            }else if(sp instanceof TuLanh && sp.loaiSanPham() == "TL"){
                String sqlTL = "insert into tulanh(masp, dungtich, congnghe) values(?, ?, ?)";
                PreparedStatement stmTL = conn.prepareStatement(sqlTL);
                TuLanh tl = (TuLanh)sp;
                stmTL.setString(1, tl.getiD());
                stmTL.setDouble(2, tl.getDungTich());
                stmTL.setString(3, tl.getCongNghe());
                stmTL.executeUpdate();
            }
        }
    }
    public void sapXepGiaBan(){
        list = list.stream().sorted(Comparator.comparingDouble(SanPham::giaBan).reversed().thenComparing(SanPham::getTenSP)).collect(Collectors.toCollection(ArrayList::new));
    }
    public ArrayList<SanPham> loc(String hangSX){
        return list.stream().filter(sp -> sp.getHangSX().toLowerCase().equals(hangSX.toLowerCase())).collect(Collectors.toCollection(ArrayList::new));
    }
    public Optional<SanPham> giaDatNhat(){
        return list.stream().max(Comparator.comparingDouble(SanPham::giaBan));
    }
    public double tongGiaTriTonKho(){
        return list.stream().mapToDouble(SanPham::giaTriTonKho).sum();
    }
    public ArrayList<Tivi> lietKeTiVi(){
        return list.stream().filter(sp -> sp.loaiSanPham().equalsIgnoreCase("TV")).map(Tivi.class::cast).collect(Collectors.toCollection(ArrayList::new));
    }
    public Map<String, Long> demTheoHang(){
        return list.stream().collect(Collectors.groupingBy(SanPham::getHangSX, Collectors.counting()));
    }
}
