package QuanLyDonHang;

public class SanPham {
    private String tenSanPham;
    private double donGia;
    private int soLuong;

    public SanPham(String tenSanPham, double donGia, int soLuong) {
        this.tenSanPham = tenSanPham;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }
    public double tinhTien(){
        return donGia * soLuong;
    }
    public String getTenSanPham(){
        return tenSanPham;
    }
    public double getDonGia(){
        return donGia;
    }
    public int getSoLuong(){
        return soLuong;
    }

    @Override
    public String toString() {
        return "SanPham{" +
                "tenSanPham='" + tenSanPham + '\'' +
                ", donGia=" + donGia +
                ", soLuong=" + soLuong +
                '}';
    }
}
