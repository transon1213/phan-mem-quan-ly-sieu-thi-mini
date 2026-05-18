/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.tranxuan.phanmemquanlysieuthimini.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import vn.tranxuan.phanmemquanlysieuthimini.dto.HoaDonChiTiet;
import vn.tranxuan.phanmemquanlysieuthimini.utils.DBHelper;

/**
 *
 * @author Son
 */
public class HoaDonChiTietDAO {

    public List<HoaDonChiTiet> getByHoaDonId(int hoaDonId) {
        List<HoaDonChiTiet> list = new ArrayList<>();

        String sql = """
            SELECT 
                sp.Ten AS TenSP,
                ct.SoLuong,
                ct.DonGia,
                ct.ThanhTien
            FROM HoaDonChiTiet ct
            JOIN SanPham sp ON ct.SanPhamId = sp.Id
            WHERE ct.HoaDonId = ?
        """;

        try (
            Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, hoaDonId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                HoaDonChiTiet ct = new HoaDonChiTiet();
                ct.setTenSP(rs.getString("TenSP"));
                ct.setSoLuong(rs.getInt("SoLuong"));
                ct.setDonGia(rs.getDouble("DonGia"));
                ct.setThanhTien(rs.getDouble("ThanhTien"));
                list.add(ct);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    
    public void deleteByHoaDonId(int hoaDonId) {
    String sql = "DELETE FROM HoaDonChiTiet WHERE HoaDonId = ?";
    try (
        Connection con = DBHelper.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setInt(1, hoaDonId);
        ps.executeUpdate(); // CHỈ DELETE
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void insert(HoaDonChiTiet ct) {
        String sql = """
            INSERT INTO HoaDonChiTiet
            (HoaDonId, SanPhamId, SoLuong, DonGia, ThanhTien)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ct.getHoaDonId());
            ps.setInt(2, ct.getSanPhamId());
            ps.setInt(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia());
            ps.setDouble(5, ct.getThanhTien());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    

   
}


