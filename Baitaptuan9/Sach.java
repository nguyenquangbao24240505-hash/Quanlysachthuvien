package baitaptuan9;
import java.util.Scanner;
public abstract class Sach implements IThanhTien { //nếu trong thân có method trừu tượng thì lớp cha phải biến thành abstract, lớp trừu tượng không tạo ra được đối tượng.
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan; 
    protected static Scanner sc = new Scanner( System.in);
    // constructor mặc định 
    public Sach() {
    }
    // construtor đầy đủ tham số
    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }
    // Hàm nhập thông tin chung
    public void nhapThongTin(){
         System.out.println("Nhap ma sach: ");
         this.maSach = sc.nextLine();
         System.out.println("Nhap ngay nhap: ");
         this.ngayNhap = sc.nextLine();
         System.out.println("Nhap don gia: ");
         this.donGia = Double.parseDouble(sc.nextLine());
         System.out.println("Nhap so luong: ");
         this.soLuong = Integer.parseInt(sc.nextLine());
         System.out.println("Nhap nha xuat ban: ");
         this.nhaXuatBan = sc.nextLine();      
    }
   
    // Hiển thị thông tin sách 
    public void hienThiThongTin(){
        System.out.println("Ma sach: " +maSach);
        System.out.println("Ngay nhap: " +ngayNhap);
        System.out.println("Don gia: " +donGia);
        System.out.println("So luong: " +soLuong);
        System.out.println("Nha xuat ban: " +nhaXuatBan);     
    }
    // Tính thành tiền 
    public abstract double tinhThanhTien(); //lớp cha quy định lớp con làm method tinhThanhTien vì nó trừu tượng, nếu lớp con không làm thì báo lỗi, còn không phải abstract method thì lớp con có quyền triển khai hoặc không.
}//end class 