package Thuchanh10.Managements;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

import Thuchanh10.Entities.*;

public class DanhSachUngVien {
    public ArrayList<UngVien> danhSachUngVien;
    public DanhSachUngVien() {
        this.danhSachUngVien = new ArrayList<UngVien>();
    }
    public void them(UngVien ungVien) {
        for(UngVien uv : danhSachUngVien) {
            if(uv.getiD().equals(ungVien.getiD())) {
                System.out.println("Ung vien da ton tai!");
                return;
            }
        }
        danhSachUngVien.add(ungVien);
    }
    public void themDB() throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO ungvien (MaUngVien, HoTen, DiaChi, NgaySinh, QueQuan, SoDienThoai, Email, LoaiUngVien) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement stm = conn.prepareStatement(sql);
        for(UngVien ungVien : danhSachUngVien) {
            stm.setString(1, ungVien.getiD());
            stm.setString(2, ungVien.getHoTen());
            stm.setString(3, ungVien.getDiaChi());
            stm.setDate(4, Date.valueOf(ungVien.getNgaySinh()));
            stm.setString(5, ungVien.getQueQuan());
            stm.setString(6, ungVien.getSoDienThoai());
            stm.setString(7, ungVien.getEmail());
            stm.setString(8, ungVien.PhanLoai());
            stm.executeUpdate();
            if (ungVien instanceof UngVienCoKN && ungVien.PhanLoai().equals("EXPERIENCE")) {
                String sqlCoKN = "INSERT INTO ungvienkinhnghiem (MaUngVien, SoNamKinhNghiem, KyNangChuyenMon, NoiLamViecGanNhat) VALUES (?, ?, ?, ?)";
                PreparedStatement stmkn = conn.prepareStatement(sqlCoKN);
                UngVienCoKN uvCoKN = (UngVienCoKN) ungVien;
                stmkn.setString(1, uvCoKN.getiD());
                stmkn.setInt(2, uvCoKN.getSoNamKinhNghiem());
                stmkn.setString(3, uvCoKN.getKiNangChuyenMon());
                stmkn.setString(4, uvCoKN.getNoiLamViecGanNhat());
                stmkn.executeUpdate();
            } else if (ungVien instanceof UngVienMoiTotNghiep && ungVien.PhanLoai().equals("FRESHER")) {
                String sqlMoiTN = "insert into ungvienmoitotnghiep(MaUngVien, thoidiemtotnghiep, xeploaitotnghiep, truongtotnghiep) values(?, ?, ?, ?)";
                PreparedStatement stmMTN = conn.prepareStatement(sqlMoiTN);
                UngVienMoiTotNghiep uvMoiTN = (UngVienMoiTotNghiep) ungVien;
                stmMTN.setString(1, uvMoiTN.getiD());
                stmMTN.setDate(2, Date.valueOf(uvMoiTN.getThoiDiemTotNghiep()));
                stmMTN.setString(3, uvMoiTN.getXepLoaiTotNghiep());
                stmMTN.setString(4, uvMoiTN.getTruongTotNghiep());
                stmMTN.executeUpdate();
            } else if (ungVien instanceof SinhVienThucTap && ungVien.PhanLoai().equals("INTERN")){
                String sqlSVTT = "insert into sinhvienthuctap(maungvien, chuyennganh, hocky, truongdanghoc, ngaydukientotnghiep) values (?, ?, ?, ?, ?)";
                PreparedStatement stmSVTT = conn.prepareStatement(sqlSVTT);
                SinhVienThucTap uvSVTT = (SinhVienThucTap) ungVien;
                stmSVTT.setString(1, uvSVTT.getiD());
                stmSVTT.setString(2, uvSVTT.getChuyenNganh());
                stmSVTT.setInt(3, uvSVTT.getHocKy());
                stmSVTT.setString(4, uvSVTT.getTruongDangHoc());
                stmSVTT.setDate(5, Date.valueOf(uvSVTT.getNgayDuKienTotNghiep()));
                stmSVTT.executeUpdate();
            }
        }
    }
    public void capNhatDB(){
        String sql = "update UngVien set hoten = ?, diaChi = ?, ngaysinh = ? Where MaUngVien = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql);){
            stm.setString(1, "Tu Minh Duc");
            stm.setString(2, "26 Le Thanh Ton");
            stm.setDate(3, Date.valueOf("2007-8-7"));
            stm.setString(4, "UV01");
            int row = stm.executeUpdate();
            System.out.println("Da cap nhat: " + row + " dòng");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void xoaDB(){//dùng nếu có delete cascade, xóa ở bảng cha thì tự động xóa ở các bảng con
        String sql = "Delete from UngVien Where MaUngVien = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql)){
            stm.setString(1, "UV01");
            int row = stm.executeUpdate();
            System.out.println("Da xoa: " + row + " dòng");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void xoaDB(String iD) throws SQLException { //Dùng nếu ko có delete cascade, xóa ở các bảng con trước, sau đó xóa ở bảng cha
    String sqlKN = "DELETE FROM UngVienKinhNghiem WHERE MaUngVien = ?";
    String sqlTN = "DELETE FROM UngVienMoiTotNghiep WHERE MaUngVien = ?";
    String sqlTT = "DELETE FROM SinhVienThucTap WHERE MaUngVien = ?";
    String sqlChung = "DELETE FROM UngVien WHERE MaUngVien = ?";

    try (Connection conn = DBConnection.getConnection()) {
        conn.setAutoCommit(false);
        try (PreparedStatement stmKN = conn.prepareStatement(sqlKN);
             PreparedStatement stmTN = conn.prepareStatement(sqlTN);
             PreparedStatement stmTT = conn.prepareStatement(sqlTT);
             PreparedStatement stmChung = conn.prepareStatement(sqlChung)) {

            // 1. Xóa ở các bảng con trước
            stmKN.setString(1, iD);
            stmKN.executeUpdate();

            stmTN.setString(1, iD);
            stmTN.executeUpdate();

            stmTT.setString(1, iD);
            stmTT.executeUpdate();

            // 2. Xóa ở bảng cha sau cùng
            stmChung.setString(1, iD);
            if (stmChung.executeUpdate() == 0) {
                System.out.println("Khong tim thay ung vien trong database: " + iD);
            }

            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        }
    }
    }
    public void hienThi() throws SQLException{
        String sql = "select * from UngVien";
        String sqlkn = "select * from UngVienKinhNghiem";
        String sqlmtn = "select * from UngVienMoiTotNghiep";
        String sqlsvtt = "select * from SinhVienThucTap";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement stm = conn.prepareStatement(sql);
            PreparedStatement stmkn = conn.prepareStatement(sqlkn);
            PreparedStatement stmtn = conn.prepareStatement(sqlmtn);
            PreparedStatement stmsvtt = conn.prepareStatement(sqlsvtt);

            ResultSet rs = stm.executeQuery();
            ResultSet rskn = stmkn.executeQuery();
            ResultSet rsmtn = stmtn.executeQuery();
            ResultSet rssvtt = stmsvtt.executeQuery();
            while(rs.next()){
                String id = rs.getNString(1);
                String hoTen = rs.getNString(2);
                Date ngaySinh = rs.getDate(3);
                String diaChi = rs.getNString(4);
                String queQuan = rs.getNString(5);
                String sdt = rs.getString(6);
                String email = rs.getString(7);
                String loaiUngVien = rs.getString(8);
                System.out.println(id + "|" + hoTen + "|" + ngaySinh + "|" + diaChi + "|" + queQuan + "|" + sdt + "|" + email + "|" + loaiUngVien);
                if(loaiUngVien.equals("EXPERIENCE")){
                    while(rskn.next()){
                        String idkn = rskn.getNString(1);
                        int snkn = rskn.getInt(2);
                        String knCM = rskn.getNString(3);
                        String nLVGN = rskn.getNString(4);
                        System.out.println(idkn + "|" + snkn + "|" + knCM + "|" + nLVGN);
                    }
                }else if(loaiUngVien.equals("FRESHER")){
                    while(rsmtn.next()){
                        String idmtn = rsmtn.getNString(1);
                        Date tDTN = rsmtn.getDate(2);
                        String xL = rsmtn.getNString(3);
                        String TTN = rsmtn.getNString(4);
                        System.out.println(idmtn + "|" + tDTN + "|" + xL + "|" + TTN);
                    }
                }else if(loaiUngVien.equals("INTERN")){
                    while(rssvtt.next()){
                        String idmtn = rssvtt.getNString(1);
                        String cN = rssvtt.getNString(2);
                        int hK = rssvtt.getInt(3);
                        String tDH = rssvtt.getNString(4);
                        Date DKRT = rssvtt.getDate(5);
                        System.out.println(idmtn + "|" + cN + "|" + hK + "|" + tDH + "|" + DKRT);
                    }
                }else{
                    throw new IllegalArgumentException("Ung Vien Khong Hop Le");
                }
            }
        }
    }
    public void hienThi(String loai) throws SQLException{
        String sql = "select * from UngVien Where LoaiUngVien = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, loai);
            ResultSet rs = stm.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int soCot = rsmd.getColumnCount();
            while(rs.next()){
                for(int i = 1; i <= soCot; i++){
                    System.out.println(rsmd.getColumnLabel(i) + ": " + rs.getObject(i) + " ");
                }System.out.println();
            }
        }
    }
    public void hienThi(String hoTen, String email) throws SQLException{
        String sql = "select * from UngVien Where hoTen = ? or email = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, hoTen);
            stm.setString(2, email);
            ResultSet rs = stm.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int soCot = rsmd.getColumnCount();
            while(rs.next()){
                for(int i = 1; i <= soCot; i++){
                    System.out.println(rsmd.getColumnLabel(i) + ": " + rs.getObject(i) + " ");
                }System.out.println();
            }
        }
    }
}