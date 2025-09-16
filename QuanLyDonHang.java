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
        int soDon = NhapSoNguyenDuong(sc);
        sc.nextLine();
        for (int i = 0; i < soDon; i++) {
            System.out.println("=========== Đơn hàng " + (i + 1) + " ===========");
            System.out.print("Mã đơn hàng: ");
            String maDonHang = KhongDeTrong(sc);
            System.out.print("Tên khách hàng: ");
            String tenKhachHang = KhongDeTrong(sc);
            DonHang DonHangThem = new DonHang(maDonHang, tenKhachHang);
            
            System.out.print("Nhập số lượng sản phần: ");
            int soLuongSanPham = NhapSoNguyenDuong(sc);
            sc.nextLine();
            
            for (int j = 0; j < soLuongSanPham; j++) {
                System.out.println("=========== Nhập sản phần " + (j + 1) + " ===========");
                System.out.println("Tên sản phần: ");
                String tenSanPham = KhongDeTrong(sc);
                System.out.println("Giá: ");
                double gia = NhapThucDuong(sc);
                System.out.println("Số lượng: ");
                int soLuong = NhapSoNguyenDuong(sc);
                sc.nextLine();

                SanPham sanPham = new SanPham( tenSanPham, gia, soLuong);
                DonHangThem.themSanPham(sanPham);
                System.out.println("Đã thêm sản phẩm: " + tenSanPham);
            }
            donHangs.add(DonHangThem);
            System.out.println("Đã thêm đơn hàng: " + maDonHang + " Thàng Công");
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
    public static int NhapSoNguyenDuong(Scanner sc) {
        int a=0;
        while (true) {
            try {
                    a = sc.nextInt();

                    if (a > 0) {
                        return a; // hợp lệ thì thoát luôn
                    } else {
                        System.out.println("Lỗi: Số phải lớn hơn 0. Vui lòng nhập lại!");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Lỗi: Bạn phải nhập số nguyên! Vui lòng nhập lại!");
                    sc.nextLine(); 
                }
        }
    }
    public static int NhapThucDuong(Scanner sc) {
        int a=0;
        while (true) {
            try {
                    a = sc.nextInt();

                    if (a > 0) {
                        return a; // hợp lệ thì thoát luôn
                    } else {
                        System.out.println("Lỗi: Số phải lớn hơn 0. Vui lòng nhập lại!");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Lỗi: Bạn phải nhập số nguyên! Vui lòng nhập lại!");
                    sc.nextLine(); 
                }
        }
    }
    public static String KhongDeTrong(Scanner sc) {
        String a = sc.nextLine();
        while (a.isEmpty()) {
            System.out.println("Lỗi: Bạn phải nhập chỗi! Vui nhập lại!");
            a = sc.nextLine();
        }
        return a;
    }
}
