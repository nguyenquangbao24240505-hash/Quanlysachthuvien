package baitapquanlysach;
import java.util.ArrayList;
public class Test {
    public static void main(String[] args) {
        //Tạo đối tượng bằng constructor
        Sach s1 = new Sach("S01", "Lap trinh Java",
                "Nguyen Van A", 2025, 10);

        Sach s2 = new Sach("S02", "Lap trinh C++",
                "Nguyen Van B", 2024, 15);

        //Arraylist để lưu trữ sách
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        //Thêm sách vào ArrayList
        danhSachSach.add(s1);
        danhSachSach.add(s2);

        //Hiển thị thông tin sách 
        for (Sach s : danhSachSach) {
            s.hienThiThongTin();
            System.out.println("------------------");
        }

        //Đếm số lượng sách 
        System.out.println("Tong so sach: " + danhSachSach.size());

        //Sử dụng getter 
        System.out.println("Ma sach dau tien: " + s1.getMaSach());

        //Sử dụng setter 
        s1.setSoLuong(20);
        System.out.println("So luong sau khi sua: " + s1.getSoLuong());

        //Kiểm tra dữ liệu
        s1.setSoLuong(-5);
        s1.setNamXuatBan(2030);
    }
} //end class 


