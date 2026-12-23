CREATE DATABASE QuanLyUngVien;
GO
USE QuanLyUngVien;
GO

-- Bảng thông tin chung của tất cả ứng viên
CREATE TABLE UngVien (
    MaUngVien    nvarchar(50) PRIMARY KEY,
    HoTen        NVARCHAR(100) NOT NULL,
    NgaySinh     DATE          NOT NULL,
    DiaChi       NVARCHAR(200),            -- địa chỉ thường trú
    QueQuan      NVARCHAR(100),
    SoDienThoai  VARCHAR(15),
    Email        VARCHAR(100),
    LoaiUngVien  VARCHAR(10) NOT NULL
        CHECK (LoaiUngVien IN ('EXPERIENCE', 'FRESHER', 'INTERN'))
);
GO

-- Ứng viên có kinh nghiệm
CREATE TABLE UngVienKinhNghiem (
    MaUngVien      nvarchar(50) PRIMARY KEY,
    SoNamKinhNghiem INT NOT NULL CHECK (SoNamKinhNghiem >= 0),
    KyNangChuyenMon NVARCHAR(200),         -- Java, .Net, C, Android, iOS...
    NoiLamViecGanNhat NVARCHAR(150),
    FOREIGN KEY (MaUngVien) REFERENCES UngVien(MaUngVien) ON DELETE CASCADE
);
GO

-- Ứng viên mới tốt nghiệp
CREATE TABLE UngVienMoiTotNghiep (
    MaUngVien      nvarchar(50) PRIMARY KEY,
    ThoiDiemTotNghiep DATE,
    XepLoaiTotNghiep  NVARCHAR(20),        -- Xuất sắc, Giỏi, Khá, Trung bình
    TruongTotNghiep   NVARCHAR(150),
    FOREIGN KEY (MaUngVien) REFERENCES UngVien(MaUngVien) ON DELETE CASCADE
);
GO

-- Sinh viên thực tập
CREATE TABLE SinhVienThucTap (
    MaUngVien       nvarchar(50) PRIMARY KEY,
    ChuyenNganh     NVARCHAR(100),
    HocKy           INT CHECK (HocKy > 0),
    TruongDangHoc   NVARCHAR(150),
    NgayDuKienTotNghiep DATE,
    FOREIGN KEY (MaUngVien) REFERENCES UngVien(MaUngVien) ON DELETE CASCADE
);
GO

-- Dữ liệu mẫu để test
INSERT INTO UngVien (MaUngVien, HoTen, NgaySinh, DiaChi, QueQuan, SoDienThoai, Email, LoaiUngVien)
VALUES (N'UV00', N'Nguyễn Văn A', '1995-05-10', N'Quận 1, TP.HCM', N'Nghệ An', '0901234567', 'EXPERIENCE');
INSERT INTO UngVienKinhNghiem (MaUngVien, SoNamKinhNghiem, KyNangChuyenMon, NoiLamViecGanNhat)
VALUES (N'UV00', 5, N'Java, Android', N'Công ty FPT');
GO