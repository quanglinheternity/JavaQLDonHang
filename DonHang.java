package QuanLyDonHang;

import java.util.ArrayList;

public class DonHang {
    private String maDonHang;
    private String tenKhachHang;
    private ArrayList<SanPham> sanPhams = new ArrayList<>();
    
    public DonHang(String maDonHang, String tenKhachHang) {
        this.maDonHang = maDonHang;
        this.tenKhachHang = tenKhachHang;

    }
    public void themSanPham(SanPham sanPham) {
        sanPhams.add(sanPham);
    }
    public double tinhTongTien() {
        double tongTien = 0;
        for (SanPham sanPham : sanPhams) {
            tongTien += sanPham.tinhTien();
        }
        return tongTien;
    }
    public String getMaDonHang() {
        return maDonHang;
    }
    public String getTenKhachHang() {
        return tenKhachHang;
    }
    public ArrayList<SanPham> getSanPhams() {
        return sanPhams;
    }

    @Override
    public String toString() {
        return "DonHang [maDonHang=" + maDonHang + ", tenKhachHang=" + tenKhachHang + ", sanPhams=" + sanPhams + "]";
    }
}
