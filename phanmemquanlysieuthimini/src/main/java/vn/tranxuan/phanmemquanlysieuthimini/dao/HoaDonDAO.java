/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.tranxuan.phanmemquanlysieuthimini.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import vn.tranxuan.phanmemquanlysieuthimini.dto.HoaDon;
import vn.tranxuan.phanmemquanlysieuthimini.utils.DBHelper;

/**
 *
 * @author Son
 */
public class HoaDonDAO {

    public List<HoaDon> getAll() {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon ORDER BY Id DESC";

        try (
            Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setId(rs.getInt("Id"));
                hd.setNgayBan(rs.getString("NgayLap"));
                hd.setTongTien(rs.getDouble("TongTien"));
                list.add(hd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    
    
    public void delete(int hoaDonId) {
        String sql = "DELETE FROM HoaDon WHERE Id = ?";

        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, hoaDonId);
            ps.executeUpdate(); 

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int insertHoaDon(double tongTien) {
        String sql = "INSERT INTO HoaDon (NgayLap, TongTien) VALUES (GETDATE(), ?)";

        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDouble(1, tongTien);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

}


