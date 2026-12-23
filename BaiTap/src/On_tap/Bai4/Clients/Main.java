package On_tap.Bai4.Clients;

import java.io.IOException;
import java.sql.SQLException;

import On_tap.Bai4.Entities.*;
import On_tap.Bai4.Managements.DanhSachSanPham;

public class Main {
    public static void main(String[] args) throws IOException, SQLException {
        SanPham sp1 = new Tivi("SP01", "Panasonic", "Han Quoc", 50000000.0, 5, 12.5, "OLED");
        SanPham sp2 = new TuLanh("SP02", "Sony", "Han Quoc", 10000000, 10, 6.5, "Inverter");
        System.out.println(sp1.toString());
        System.out.println(sp2.toString());
        DanhSachSanPham list = new DanhSachSanPham();
        list.docFile("SanPham.txt");
        System.out.println("----------------------------");
        list.lietKe();
        //list.themDB();
        list.sapXepGiaBan();
        System.out.println("----------------------------");
        list.lietKe();
        System.out.println("----------------------------");
        list.loc("LG").forEach(System.out::println);
        list.giaDatNhat().ifPresent(System.out::println);
        System.out.println(list.tongGiaTriTonKho());
        list.lietKeTiVi().forEach(System.out::println);
        list.demTheoHang().forEach((hang, soLuong) -> System.out.println(hang + ": " + soLuong));
    }
}
