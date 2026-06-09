package exam;

import exam.SanPhamDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.List;

public class SanPhamForm extends JFrame {

    private JTextField txtMaSP, txtTenSP, txtLoaiSP, txtGia;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnHienThi, btnThem, btnCapNhat, btnXoa, btnReset;

    private final SanPhamDAO dao = new SanPhamDAO();
    private final DecimalFormat formatter = new DecimalFormat("#,###");

    public SanPhamForm() {
        setTitle("Quan Ly San Pham — JDBC");
        setSize(800, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        taoPanelNhapLieu();
        taoBangDuLieu();
        taoPanelNut();

        setVisible(true);
    }

    // ===== PANEL NHAP LIEU =====
    private void taoPanelNhapLieu() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Thong tin San Pham"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 12, 6, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Ma SP:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtMaSP = new JTextField(25);
        panel.add(txtMaSP, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Ten SP:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtTenSP = new JTextField(25);
        panel.add(txtTenSP, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Loai SP:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtLoaiSP = new JTextField(25);
        panel.add(txtLoaiSP, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("Gia (VND):"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtGia = new JTextField(25);
        panel.add(txtGia, gbc);

        add(panel, BorderLayout.NORTH);
    }

    // ===== BANG DU LIEU =====
    private void taoBangDuLieu() {
        String[] columns = {"Ma SP", "Ten SP", "Loai SP", "Gia (VND)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(26);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtMaSP.setText(tableModel.getValueAt(row, 0).toString());
                    txtTenSP.setText(tableModel.getValueAt(row, 1).toString());
                    txtLoaiSP.setText(tableModel.getValueAt(row, 2).toString());
                    String giaStr = tableModel.getValueAt(row, 3).toString().replace(",", "");
                    txtGia.setText(giaStr);
                    txtMaSP.setEditable(false);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(760, 220));
        add(scrollPane, BorderLayout.CENTER);
    }

    // ===== PANEL NUT =====
    private void taoPanelNut() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 12));
        btnHienThi = new JButton("Hien thi");
        btnThem    = new JButton("Them");
        btnCapNhat = new JButton("Cap nhat");
        btnXoa     = new JButton("Xoa");
        btnReset   = new JButton("Reset");

        Dimension size = new Dimension(110, 36);
        for (JButton btn : new JButton[]{btnHienThi, btnThem, btnCapNhat, btnXoa, btnReset}) {
            btn.setPreferredSize(size);
            panel.add(btn);
        }

        btnHienThi.addActionListener(e -> xuLyHienThi());
        btnThem.addActionListener(e -> xuLyThem());
        btnCapNhat.addActionListener(e -> xuLyCapNhat());
        btnXoa.addActionListener(e -> xuLyXoa());
        btnReset.addActionListener(e -> xuLyReset());

        add(panel, BorderLayout.SOUTH);
    }

    // ===== XU LY HIEN THI =====
    private void xuLyHienThi() {
        try {
            List<SanPham> list = dao.getAll();
            tableModel.setRowCount(0);
            for (SanPham sp : list) {
                tableModel.addRow(new Object[]{
                        sp.getMaSP(), sp.getTenSP(),
                        sp.getLoaiSP(), formatter.format(sp.getGia())
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Bang exam.SanPham dang trong.");
            }
        } catch (SQLException ex) {
            showError("Loi ket noi CSDL", ex);
        }
    }

    // ===== XU LY THEM =====
    private void xuLyThem() {
        String maSP   = txtMaSP.getText().trim();
        String tenSP  = txtTenSP.getText().trim();
        String loaiSP = txtLoaiSP.getText().trim();
        String giaStr = txtGia.getText().trim();

        if (maSP.isEmpty() || tenSP.isEmpty() || loaiSP.isEmpty() || giaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui long dien day du thong tin!",
                    "Canh bao", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double gia;
        try {
            gia = Double.parseDouble(giaStr);
            if (gia < 0) {
                JOptionPane.showMessageDialog(this, "Gia phai >= 0!",
                        "Canh bao", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Gia phai la so! VD: 1500000",
                    "Canh bao", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            if (dao.exists(maSP)) {
                JOptionPane.showMessageDialog(this,
                        "Ma '" + maSP + "' da ton tai! Nhap ma khac.",
                        "Trung ma", JOptionPane.WARNING_MESSAGE);
                return;
            }
            SanPham sp = new SanPham(maSP, tenSP, loaiSP, gia);
            if (dao.insert(sp)) {
                JOptionPane.showMessageDialog(this, "Them thanh cong!");
                xuLyHienThi();
                xuLyReset();
            }
        } catch (SQLException ex) {
            showError("Loi khi them", ex);
        }
    }

    // ===== XU LY CAP NHAT =====
    private void xuLyCapNhat() {
        String maSP   = txtMaSP.getText().trim();
        String tenSP  = txtTenSP.getText().trim();
        String loaiSP = txtLoaiSP.getText().trim();
        String giaStr = txtGia.getText().trim();

        if (maSP.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chon 1 san pham tu bang truoc!",
                    "Canh bao", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (tenSP.isEmpty() || loaiSP.isEmpty() || giaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Dien day du thong tin!",
                    "Canh bao", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double gia;
        try {
            gia = Double.parseDouble(giaStr);
            if (gia < 0) {
                JOptionPane.showMessageDialog(this, "Gia phai >= 0!",
                        "Canh bao", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Gia phai la so!",
                    "Canh bao", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Cap nhat san pham " + maSP + "?", "Xac nhan",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            SanPham sp = new SanPham(maSP, tenSP, loaiSP, gia);
            if (dao.update(sp)) {
                JOptionPane.showMessageDialog(this, "Cap nhat thanh cong!");
                xuLyHienThi();
                xuLyReset();
            }
        } catch (SQLException ex) {
            showError("Loi khi cap nhat", ex);
        }
    }

    // ===== XU LY XOA =====
    private void xuLyXoa() {
        String maSP = txtMaSP.getText().trim();
        if (maSP.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chon 1 san pham tu bang truoc!",
                    "Canh bao", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xoa san pham " + maSP + "?\nKhong the hoan tac!",
                "Xac nhan xoa", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            if (dao.delete(maSP)) {
                JOptionPane.showMessageDialog(this, "Xoa thanh cong!");
                xuLyHienThi();
                xuLyReset();
            }
        } catch (SQLException ex) {
            showError("Loi khi xoa", ex);
        }
    }

    // ===== XU LY RESET =====
    private void xuLyReset() {
        txtMaSP.setText("");
        txtTenSP.setText("");
        txtLoaiSP.setText("");
        txtGia.setText("");
        txtMaSP.setEditable(true);
        table.clearSelection();
        txtMaSP.requestFocus();
    }

    private void showError(String msg, SQLException ex) {
        JOptionPane.showMessageDialog(this, msg + ":\n" + ex.getMessage(),
                "Loi", JOptionPane.ERROR_MESSAGE);
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SanPhamForm::new);
    }
}
