package vn.tranxuan.phanmemquanlysieuthimini.ui;

import vn.tranxuan.phanmemquanlysieuthimini.dao.SanPhamDAO;
import vn.tranxuan.phanmemquanlysieuthimini.dto.SanPham;

public class TestSanPhamDAO {
    public static void main(String[] args) {
        SanPhamDAO dao = new SanPhamDAO();

        for (SanPham sp : dao.getAll()) {
            System.out.println(
                sp.getId() + " | " +
                sp.getTen() + " | " +
                sp.getLoai() + " | " +
                sp.getGia()
            );
        }
    }
}
