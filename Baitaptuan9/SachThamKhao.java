package baitaptuan9;
public class SachThamKhao extends Sach {
    protected double thue;
    //constructor mặc định
    public SachThamKhao () {
        super();
    }
    //constructor đầy đủ tham số

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }
    //Hàm nhập thông tin sách tham khảo
    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        System.out.println("Nhap thue: ");
        this.thue = Double.parseDouble(sc.nextLine());      
    }
    //tính thành tiền
    @Override 
    public double tinhThanhTien () {
        return soLuong * donGia + thue;
    }
    //hiển thị thông tin sách tham khảo 
    @Override 
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Thue: " +thue);
        System.out.println("Thanh tien: " +tinhThanhTien());
    }
} //end class
