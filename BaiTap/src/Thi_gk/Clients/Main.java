package Thi_gk.Clients;

import Thi_gk.Entities.*;
import Thi_gk.Management.DanhSachTaiLieu;

public class Main {
    public static void main(String []args) throws Exception{
        TaiLieu tl1 = new TapChi("TL01", "Tai Lieu 1", "ABC", 2026, 7, 1);
        TaiLieu tl2 = new Sach("TL02", "Sach 1", "ABC", 2026, 7, "ABC", 10000);
        TaiLieu tl3 = new TapChi("TL03", "Tai Lieu 1", "DEF", 2026, 7, 1);
        System.out.println(tl1.toString());
        System.out.println(tl2.toString());
        System.out.println("------------------------------");
        DanhSachTaiLieu list = new DanhSachTaiLieu();
        list.them(tl2);
        list.them(tl1);
        list.them(tl3);
        System.out.println("------------------------------");
        list.lietKe();
        System.out.println("------------------------------");
        list.sapXep();
        list.lietKe();
        System.out.println("------------------------------");
        list.lietKe("ABC");
        System.out.println("------------------------------");
        DanhSachTaiLieu list1 = new DanhSachTaiLieu();
        list1.docFile("TaiLieu.txt");
        list1.lietKe();
    }
}
