package On_tap.Bai3.Clients;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

import On_tap.Bai3.Entities.NhanVien;
import On_tap.Bai3.Entities.NhanVienChinhThuc;
import On_tap.Bai3.Entities.NhanVienThoiVu;
import On_tap.Bai3.Management.DanhSachNhanVien;

public class main {
    public static void main(String []args) throws IOException, SQLException{
        /*NhanVien nv1 = new NhanVienChinhThuc("NV001", "ABC", "XXX", 1972, 650000    , 1.5, 5);
        NhanVien nv2 = new NhanVienThoiVu("NV002", "BCD", "YYY", 1962, 3.5, 100000.0);
        System.out.println(nv1.toString());
        System.out.println(nv2.toString());*/
        DanhSachNhanVien list = new DanhSachNhanVien();
        System.out.println("---------------------------");
        list.docFile("NhanVien.txt");
        list.lietKe();
        DanhSachNhanVien DB = new DanhSachNhanVien();
        System.out.println("---------------------------");
        DB.docFile("NhanVien.txt");
        //DB.ThemDB();
        //DB.CapNhatDB();
        DB.xoaDB();
        list.sapXep();
        System.out.println("---------------------------");
        list.lietKe();
        System.out.println("Luong cao nhat: " + list.timLuongCaoNhat());
        System.out.println("Tong luong thoi vu: " + list.tinhTongLuong(NhanVienThoiVu.class));
        System.out.println("Tong luong chinh thuc: " + list.tinhTongLuong(NhanVienChinhThuc.class));
        System.out.println("Tong luong theo phong ban: " + list.tinhTongLuongTheoPhongBan());
        System.out.println("Danh sach ten nhan vien luong cao: " + list.danhSachTenNhanVienLuongCao());
        System.out.println("---------------------------");
        System.out.println(list.danhSachNhanVienIt());
        list.sapXepNamSinh();
        list.lietKe();
        //list.xoa();
        System.out.println("---------------------------");
        list.lietKe();
        System.out.println(list.dem());
        System.out.println(list.danhSachNhanVienSau2000());
        System.out.println("---------------------------");
        System.out.println(list.luongTrungBinhTV());
        System.out.println(list.noiTen());
        list.nhanVienLuongCaoNhat().forEach((System.out::println));
        list.nhanVienLuongCaoThuHai().ifPresent((System.out::println));
    }
}
