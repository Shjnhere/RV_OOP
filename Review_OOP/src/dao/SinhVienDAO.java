package dao;

import model.SinhVien;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {

    public void them(SinhVien sv) throws Exception {
        String sql = "INSERT INTO sinhvien VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoTen());
            ps.setDate(3, Date.valueOf(sv.getNgaySinh()));
            ps.setString(4, sv.getNganh());
            ps.setDouble(5, sv.getDiemTB());
            ps.setString(6, sv.getLopSH());

            ps.executeUpdate();
        }
    }

    public List<SinhVien> getAll() throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("maSV"),
                        rs.getString("hoTen"),
                        rs.getDate("ngaySinh").toLocalDate(),
                        rs.getString("nganh"),
                        rs.getDouble("diemTB"),
                        rs.getString("lopSH")
                ));
            }
        }
        return list;
    }
    
 // XÓA SINH VIÊN
    public void xoa(String maSV) throws Exception {
        String sql = "DELETE FROM sinhvien WHERE maSV = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maSV);
            ps.executeUpdate();
        }
    }
    
 // SỬA SINH VIÊN
    public void sua(SinhVien sv) throws Exception {
        String sql = "UPDATE sinhvien SET hoTen=?, ngaySinh=?, nganh=?, diemTB=?, lopSH=? WHERE maSV=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sv.getHoTen());
            ps.setDate(2, Date.valueOf(sv.getNgaySinh()));
            ps.setString(3, sv.getNganh());
            ps.setDouble(4, sv.getDiemTB());
            ps.setString(5, sv.getLopSH());
            ps.setString(6, sv.getMaSV());

            ps.executeUpdate();
        }

    }
}