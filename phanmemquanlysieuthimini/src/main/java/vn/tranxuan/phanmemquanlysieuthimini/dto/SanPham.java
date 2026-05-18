package vn.tranxuan.phanmemquanlysieuthimini.dto;

public class SanPham {
    private int id;
    private String ten;
    private String loai;
    private double gia;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }

    public String getLoai() { return loai; }
    public void setLoai(String loai) { this.loai = loai; }

    public double getGia() { return gia; }
    public void setGia(double gia) { this.gia = gia; }
}
