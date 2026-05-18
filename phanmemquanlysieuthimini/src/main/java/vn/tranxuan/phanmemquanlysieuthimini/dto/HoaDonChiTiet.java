package vn.tranxuan.phanmemquanlysieuthimini.dto;

public class HoaDonChiTiet {

    private int hoaDonId;
    private int sanPhamId;
    private String tenSP;
    private int soLuong;
    private double donGia;
    private double thanhTien;

    
    public int getHoaDonId() {
        return hoaDonId;
    }

    public int getSanPhamId() {
        return sanPhamId;
    }

    public String getTenSP() {
        return tenSP;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    
    public void setHoaDonId(int hoaDonId) {
        this.hoaDonId = hoaDonId;
    }

    public void setSanPhamId(int sanPhamId) {
        this.sanPhamId = sanPhamId;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }
}
