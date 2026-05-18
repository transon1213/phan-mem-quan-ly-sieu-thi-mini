package vn.tranxuan.phanmemquanlysieuthimini.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import vn.tranxuan.phanmemquanlysieuthimini.dto.SanPham;
import vn.tranxuan.phanmemquanlysieuthimini.utils.DBHelper;

public class SanPhamDAO {

    
    public List<SanPham> getAll() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham";

        try (
            Connection con = DBHelper.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setId(rs.getInt("Id"));
                sp.setTen(rs.getString("Ten"));
                sp.setLoai(rs.getString("Loai"));
                sp.setGia(rs.getDouble("Gia"));
                list.add(sp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    
    public void insert(SanPham sp) {
        String sql = "INSERT INTO SanPham (Ten, Loai, Gia) VALUES (?, ?, ?)";

        try (
            Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, sp.getTen());
            ps.setString(2, sp.getLoai());
            ps.setDouble(3, sp.getGia());
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

   
    public void update(SanPham sp) {
        String sql = "UPDATE SanPham SET Ten=?, Loai=?, Gia=? WHERE Id=?";

        try (
            Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, sp.getTen());
            ps.setString(2, sp.getLoai());
            ps.setDouble(3, sp.getGia());
            ps.setInt(4, sp.getId());
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

    
    public void delete(int id) {
        String sql = "DELETE FROM SanPham WHERE Id=?";

        try (
            Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

   
    public List<SanPham> search(String keyword) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE Ten LIKE ?";

        try (
            Connection con = DBHelper.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setId(rs.getInt("Id"));
                sp.setTen(rs.getString("Ten"));
                sp.setLoai(rs.getString("Loai"));
                sp.setGia(rs.getDouble("Gia"));
                list.add(sp);
            }
        } catch (Exception e) {
        }
        return list;
    }
}
