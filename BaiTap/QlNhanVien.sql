CREATE DATABASE QLNhanVien;
GO
USE QLNhanVien;

-- Bảng 1: thông tin chung
CREATE TABLE NhanVien (
    maNV     VARCHAR(10)   NOT NULL PRIMARY KEY,
    hoTen    NVARCHAR(100) NOT NULL,
    phongBan NVARCHAR(50)  NOT NULL,
    namSinh  INT           NOT NULL CHECK (namSinh > 1900),
    loai     VARCHAR(2)    NOT NULL CHECK (loai IN ('CT', 'TV'))
);

-- Bảng 2: nhân viên chính thức
CREATE TABLE NhanVienChinhThuc (
    maNV         VARCHAR(10) NOT NULL PRIMARY KEY,
    luongCoBan   FLOAT       NOT NULL CHECK (luongCoBan > 0),
    heSoLuong    FLOAT       NOT NULL CHECK (heSoLuong > 0),
    soNamCongTac INT         NOT NULL CHECK (soNamCongTac >= 0),
    CONSTRAINT FK_CT_NhanVien FOREIGN KEY (maNV)
        REFERENCES NhanVien(maNV) ON DELETE CASCADE
);

-- Bảng 3: nhân viên thời vụ
CREATE TABLE NhanVienThoiVu (
    maNV      VARCHAR(10) NOT NULL PRIMARY KEY,
    soGioLam  INT         NOT NULL CHECK (soGioLam > 0),
    donGiaGio FLOAT       NOT NULL CHECK (donGiaGio > 0),
    CONSTRAINT FK_TV_NhanVien FOREIGN KEY (maNV)
        REFERENCES NhanVien(maNV) ON DELETE CASCADE
);
