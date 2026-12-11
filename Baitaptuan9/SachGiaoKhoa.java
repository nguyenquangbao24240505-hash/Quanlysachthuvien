package baitaptuan9;
public class SachGiaoKhoa extends Sach{
    protected String tinhTrang;
    //constructor mặc định
    public SachGiaoKhoa(){
        super();
    }
    //constructor đầy đủ tham số

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }
    //Hàm nhập thông tin sách giáo khoa
    @Override 
    public void nhapThongTin() {
        super.nhapThongTin();
        System.out.println("Nhap tinh trang sach (Moi/Cu): ");
        this.tinhTrang = sc.nextLine();             
    } 
    //Tính thành tiền sách giáo khoa
    @Override
    public double tinhThanhTien() {
        if (tinhTrang !=null && tinhTrang.equalsIgnoreCase("Moi")){
            return soLuong * donGia;
        }
        else
            return soLuong * donGia * 0.5;
    }
    //hiển thị thông tin sách giáo khoa
    @Override
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("Tinh trang sach: " +tinhTrang);
        System.out.println("Thanh tien: " +tinhThanhTien());
    }
    
}//end class
