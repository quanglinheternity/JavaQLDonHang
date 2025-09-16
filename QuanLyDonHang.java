package QuanLyDonHang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class QuanLyDonHang {
    public static void main(String[] args) {
        DonHang donHang1 = new DonHang("DH001", "Nguyen Van A");
        donHang1.themSanPham(new SanPham("San pham 1", 10000, 2));
        donHang1.themSanPham(new SanPham("San pham 2", 15000, 7));
        // System.out.println(donHang1.tinhTongTien());
        DonHang donHang2 = new DonHang("DH002", "Nguyen Van C");
        donHang2.themSanPham(new SanPham("San pham 3", 20000, 5));
        donHang2.themSanPham(new SanPham("San pham 2", 15000, 7));
        DonHang donHang3 = new DonHang("DH003", "Nguyen Van B");
        donHang3.themSanPham(new SanPham("San pham 2", 15000, 1));
        donHang3.themSanPham(new SanPham("San pham 3", 20000, 5));
         
        Scanner sc = new Scanner(System.in);
        ArrayList<DonHang> donHangs = new ArrayList<>();
        donHangs.add(donHang1);
        donHangs.add(donHang2);
        donHangs.add(donHang3);
        System.out.println("*********** Nhập đơn hàng ***********");
        System.out.print("Nhập số lượng đơn hàng: ");
        int soDon = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < soDon; i++) {
            System.out.println("=========== Đơn hàng " + (i + 1) + " ===========");
            System.out.print("Mã đơn hàng: ");
            String maDonHang = sc.nextLine();
            System.out.print("Tên khách hàng: ");
            String tenKhachHang = sc.nextLine();
            DonHang donHang = new DonHang(maDonHang, tenKhachHang);
            DonHang DonHangThem = new DonHang(maDonHang, tenKhachHang);
            
            System.out.print("Nhập số lượng sản phần: ");
            int soLuongSanPham = sc.nextInt();
            sc.nextLine();
            
            for (int j = 0; j < soLuongSanPham; j++) {
                System.out.println("=========== Nhập sản phần " + (j + 1) + " ===========");
                System.out.println("Tên sản phần: ");
                String tenSanPham = sc.nextLine();
                System.out.println("Giá: ");
                double gia = sc.nextDouble();
                System.out.println("Số lượng: ");
                int soLuong = sc.nextInt();
                sc.nextLine();

                SanPham sanPham = new SanPham( tenSanPham, gia, soLuong);
                donHang.themSanPham(sanPham);
                DonHangThem.themSanPham(sanPham);
            }
            donHangs.add(DonHangThem);
        }
        // System.out.println(Arrays.toString(donHangs.toArray()));
        System.out.println("************ Nhập số lượng đơn hàng: " + donHangs.size() + " ************");
        DonHangPT donHangPT = new DonHangPT();
        for (DonHang donHang : donHangs) {
            donHangPT.hienThiThongTin(donHang);
        }
        System.out.println("************ Thống kê đơn hàng ************");
        System.out.println("Đơn hàng có tổng tiền Lớn nhất: " + donHangPT.timDonHangMax(donHangs).getMaDonHang() + " - Tên khách hàng: " + donHangPT.timDonHangMax(donHangs).getTenKhachHang());
        System.out.println("Đơn hàng có tổng tiền Nhỏ nhất: " + donHangPT.timDonHangMin(donHangs).getMaDonHang() + " - Tên khách hàng: " + donHangPT.timDonHangMin(donHangs).getTenKhachHang());

    }
}
