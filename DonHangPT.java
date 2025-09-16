package QuanLyDonHang;

import java.util.ArrayList;

public class DonHangPT {
    public void hienThiThongTin(DonHang donHang) {
        // System.out.println(donHang);
        System.out.println("Mã đơn hàng: " + donHang.getMaDonHang() + " - Tên khách hàng: " + donHang.getTenKhachHang());
        for (SanPham sanPham : donHang.getSanPhams()) {
            System.out.println(sanPham.toString());
        }
        System.out.println("Tổng tiền: " + donHang.tinhTongTien());

    }
    public DonHang timDonHangMax(ArrayList<DonHang> donHangs) {
        DonHang donHangMax = donHangs.get(0);
        for (DonHang donHang : donHangs) {
            if (donHang.tinhTongTien() > donHangMax.tinhTongTien()) {
                donHangMax = donHang;
            }
        }
        return donHangMax;
    }
    public DonHang timDonHangMin(ArrayList<DonHang> donHangs) {
        DonHang donHangMin = donHangs.get(0);
        for (DonHang donHang : donHangs) {
            if (donHang.tinhTongTien() < donHangMin.tinhTongTien()) {
                donHangMin = donHang;
            }
        }
        return donHangMin;
    }
}
