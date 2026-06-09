package exam;

import exam.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {

    public List<SanPham> getAll() throws SQLException {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new SanPham(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        rs.getString("LoaiSP"),
                        rs.getDouble("Gia")
                ));
            }
        }
        return list;
    }

    public boolean exists(String maSP) throws SQLException {
        String sql = "SELECT COUNT(*) FROM SanPham WHERE MaSP = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maSP);
            ResultSet rs = pstmt.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }

    public boolean insert(SanPham sp) throws SQLException {
        String sql = "INSERT INTO SanPham (MaSP, TenSP, LoaiSP, Gia) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sp.getMaSP());
            pstmt.setString(2, sp.getTenSP());
            pstmt.setString(3, sp.getLoaiSP());
            pstmt.setDouble(4, sp.getGia());
            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean update(SanPham sp) throws SQLException {
        String sql = "UPDATE SanPham SET TenSP = ?, LoaiSP = ?, Gia = ? WHERE MaSP = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sp.getTenSP());
            pstmt.setString(2, sp.getLoaiSP());
            pstmt.setDouble(3, sp.getGia());
            pstmt.setString(4, sp.getMaSP());
            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean delete(String maSP) throws SQLException {
        String sql = "DELETE FROM SanPham WHERE MaSP = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maSP);
            return pstmt.executeUpdate() > 0;
        }
    }
}
