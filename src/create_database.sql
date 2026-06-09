CREATE DATABASE IF NOT EXISTS QuanLySanPham
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE QuanLySanPham;

CREATE TABLE IF NOT EXISTS SanPham (
MaSP    VARCHAR(20)   PRIMARY KEY,
    TenSP   VARCHAR(150)  NOT NULL,
    LoaiSP  VARCHAR(100)  NOT NULL,
    Gia     DOUBLE        NOT NULL
    );

INSERT INTO SanPham (MaSP, TenSP, LoaiSP, Gia) VALUES
('SP001', 'Laptop Dell Inspiron 15',   'Laptop',      15500000),
('SP002', 'Chuot Logitech MX Master',  'Phu kien',     1890000),
('SP003', 'Ban phim co Akko 3098B',    'Phu kien',     1290000),
('SP004', 'Man hinh LG 27 inch 4K',    'Man hinh',     7500000),
('SP005', 'Tai nghe Sony WH-1000XM5',  'Tai nghe',     6990000);
