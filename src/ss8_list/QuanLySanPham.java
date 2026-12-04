package ss8_list;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
    public class QuanLySanPham {

        ArrayList<SanPham> danhSach = new ArrayList<>();

        public void them(SanPham sp) {
            danhSach.add(sp);
            System.out.println("Them san pham thanh cong!");
        }

        public void sua(int id, String ten, double gia) {
            for (SanPham sp : danhSach) {
                if (sp.getId() == id) {
                    sp.setTen(ten);
                    sp.setGia(gia);
                    System.out.println("Sua thanh cong!");
                    return;
                }
            }
            System.out.println("Khong tim thay san pham!");
        }

        public void xoa(int id) {
            for (SanPham sp : danhSach) {
                if (sp.getId() == id) {
                    danhSach.remove(sp);
                    System.out.println("Xoa thanh cong!");
                    return;
                }
            }
            System.out.println("Khong tim thay san pham!");
        }

        public void hienThi() {
            if (danhSach.isEmpty()) {
                System.out.println("Danh sach rong!");
                return;
            }

            for (SanPham sp : danhSach) {
                sp.hienThi();
            }
        }

        public void timKiem(String ten) {
            boolean timThay = false;

            for (SanPham sp : danhSach) {
                if (sp.getTen().toLowerCase().contains(ten.toLowerCase())) {
                    sp.hienThi();
                    timThay = true;
                }
            }

            if (!timThay) {
                System.out.println("Khong tim thay san pham!");
            }
        }

        public void sapXepTang() {
            Collections.sort(danhSach, Comparator.comparingDouble(SanPham::getGia));
            System.out.println("Da sap xep tang dan theo gia!");
        }

        public void sapXepGiam() {
            Collections.sort(danhSach, Comparator.comparingDouble(SanPham::getGia).reversed());
            System.out.println("Da sap xep giam dan theo gia!");
        }
   }

