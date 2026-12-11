package baitaptuan9;
import java.util.ArrayList;
public class Baitaptuan9 {
    public static void main(String[] args) {
        ArrayList<Sach> ds = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n------------QUAN LY SACH------------");
            System.out.println("1. Nhap Sach giao khoa");
            System.out.println("2. Nhap Sach tham khao");
            System.out.println("3. Xuat danh sach sach");
            System.out.println("4. Tinh thanh tien SGK");
            System.out.println("5. Tinh thanh tien STK");
            System.out.println("6. Tinh trung binh don gia STK");
            System.out.println("7. Xuat SGK theo nha xuat ban");
            System.out.println("8. Tinh tong tien tat ca sach");
            System.out.println("9. Tim kiem sach theo ma sach");
            System.out.println("10. Sua thong tin sach");
            System.out.println("11. Xoa sach");
            System.out.println("0. Thoat");
            System.out.println("--------------------------------------");
            System.out.println("Nhap lua chon: ");
            chon = Integer.parseInt(Sach.sc.nextLine());

            switch (chon) {
                case 1:
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhapThongTin();
                    ds.add(sgk);
                    break;

                case 2:
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhapThongTin();
                    ds.add(stk);
                    break;

                case 3:
                    System.out.println("\n------DANH SACH SACH------");
                    for (Sach s : ds) {
                        s.hienThiThongTin();
                        System.out.println("------------------------");
                    }
                    break;

                case 4:
                    double tongSGK = 0;
                    for (Sach s : ds) {
                        if (s instanceof SachGiaoKhoa) {
                            tongSGK += s.tinhThanhTien();
                        }
                    }
                    System.out.println("Tong tien Sach giao khoa: " + tongSGK);
                    break;

                case 5:
                    double tongSTK = 0;
                    for (Sach s : ds) {
                        if (s instanceof SachThamKhao) {
                            tongSTK += s.tinhThanhTien();
                        }
                    }
                    System.out.println("Tong tien Sach tham khao: " + tongSTK);
                    break;

                case 6:
                    double tongDonGia = 0;
                    int demSTK = 0;
                    for (Sach s : ds) {
                        if (s instanceof SachThamKhao) {
                            tongDonGia += s.donGia;
                            demSTK++;
                        }
                    }
                    if (demSTK > 0) {
                        System.out.println("Trung binh don gia Sach tham khao: " + tongDonGia/demSTK);
                    }
                    else {
                        System.out.println("Chua co sach tham khao!");
                    }
                    break;

                case 7:
                    System.out.println("Nhap nha xuat ban can tim: ");
                    String nxb = Sach.sc.nextLine();
                    for (Sach s : ds) {
                        if (s instanceof SachGiaoKhoa && s.nhaXuatBan.equalsIgnoreCase(nxb)) {
                            s.hienThiThongTin();
                            System.out.println("--------------------------------");
                        }
                    }
                    break;
                
                case 8:
                    double tongTien = 0;
                    for (Sach s : ds) {
                        tongTien += s.tinhThanhTien();
                    }
                    System.out.println("Tong tien tat ca sach: " +tongTien);
                    break;
                    
                case 9:
                    System.out.println("Nhap ma sach can tim: ");
                    String maTim = Sach.sc.nextLine();
                    boolean timThay = false;

                    for (Sach s : ds) {
                        if (maTim.equalsIgnoreCase(s.maSach)) {
                            s.hienThiThongTin();
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay) {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;
                
                case 10:
                    System.out.println("Nhap ma sach can sua: ");
                    String maSua = Sach.sc.nextLine();
                    boolean timThaySua = false;

                    for (Sach s : ds) {
                        if (maSua.equalsIgnoreCase(s.maSach)) {
                            s.nhapThongTin();
                            timThaySua = true;
                            System.out.println("Sua thong tin thanh cong!");
                            break;
                        }
                    }

                    if (!timThaySua) {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;
                    
                case 11:
                    System.out.println("Nhap ma sach can xoa: ");
                    String maXoa = Sach.sc.nextLine();
                    boolean timThayXoa = false;

                    for (int i = 0; i < ds.size(); i++) {
                        if (maXoa.equalsIgnoreCase(ds.get(i).maSach)) {
                            ds.remove(i);
                            timThayXoa = true;
                            System.out.println("Xoa sach thanh cong!");
                            break;
                        }       
                    }

                    if (!timThayXoa) {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;
                    
                case 0:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
        while (chon != 0);
    }
}//end class
