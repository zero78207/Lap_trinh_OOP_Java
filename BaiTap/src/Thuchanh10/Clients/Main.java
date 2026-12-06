package Thuchanh10.Clients;

import java.sql.SQLException;
import java.time.LocalDate;

import Thuchanh10.Entities.*;
import Thuchanh10.Managements.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        /*UngVien ungVien1 = new UngVienCoKN("UV01", "Nguyen Van A", "Duong xx, so yy", LocalDate.of(1990, 1, 1), "Ha Noi", "11111111", "xxx@gmail.com", 5, "Java", "FPT Software");
        UngVien ungVien2 = new UngVienMoiTotNghiep("UV02", "Tran Thi B", "Duong yy, so zz", LocalDate.of(1995, 2, 2), "Ho Chi Minh", "22222222", "yyy@gmail.com", LocalDate.of(2023, 6, 1), "Gioi", "Dai hoc Bach Khoa");
        UngVien ungVien3 = new SinhVienThucTap("UV03", "Le Van C", "Duong zz, so tt", LocalDate.of(1985, 3, 3), "Da Nang", "33333333", "zzz@gmail.com", "Cong Nghe Phan Mem", 8, "Dai Hoc Quy Nhon", LocalDate.of(2030, 6, 1));*/
        DanhSachUngVien list = new DanhSachUngVien();
        /*list.them(ungVien1);
        list.them(ungVien2);
        list.them(ungVien3);
        list.themDB();*/
        list.capNhatDB();
        list.xoaDB();
        list.hienThi();
        list.hienThi("FRESHER");
        list.hienThi("Nguyen Van A", "yyy@gmail.com");
    }
}
