
package mvc_phuong_tien.view;

import mvc_phuong_tien.entity.HangSanXuat;

import java.util.ArrayList;
import java.util.Scanner;

public class PhuongTienView {

    Scanner sc = new Scanner(System.in);

    public int menuChinh() {
        System.out.println("\n===== QUAN LY PHUONG TIEN GIAO THONG =====");
        System.out.println("1. Them moi phuong tien");
        System.out.println("2. Hien thi phuong tien");
        System.out.println("3. Xoa phuong tien");
        System.out.println("4. Thoat");
        System.out.print("Nhap lua chon: ");
        return nhapSoNguyen();
    }

    public int menuThem() {
        System.out.println("\n===== THEM PHUONG TIEN =====");
        System.out.println("1. Them xe tai");
        System.out.println("2. Them oto");
        System.out.println("3. Them xe may");
        System.out.print("Nhap lua chon: ");
        return nhapSoNguyen();
    }

    public int menuHienThi() {
        System.out.println("\n===== HIEN THI PHUONG TIEN =====");
        System.out.println("1. Hien thi xe tai");
        System.out.println("2. Hien thi oto");
        System.out.println("3. Hien thi xe may");
        System.out.print("Nhap lua chon: ");
        return nhapSoNguyen();
    }

    public int nhapSoNguyen() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Nhap lai so nguyen: ");
            }
        }
    }

    public double nhapSoThuc() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Nhap lai so: ");
            }
        }
    }

    public String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine();
    }

    public HangSanXuat chonHang(ArrayList<HangSanXuat> danhSach) {
        System.out.println("\n===== DANH SACH HANG SAN XUAT =====");

        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i));
        }

        int chon;

        do {
            System.out.print("Chon hang san xuat: ");
            chon = nhapSoNguyen();

            if (chon < 1 || chon > danhSach.size()) {
                System.out.println("Lua chon khong hop le!");
            }
        } while (chon < 1 || chon > danhSach.size());

        return danhSach.get(chon - 1);
    }

    public boolean xacNhanXoa() {
        System.out.print("Ban co chac chan muon xoa? (Yes/No): ");
        String chon = sc.nextLine();

        return chon.equalsIgnoreCase("Yes");
    }

    public void thongBao(String thongBao) {
        System.out.println(thongBao);
    }

    public void nhanEnter() {
        System.out.println("Nhan Enter de quay lai menu");
        sc.nextLine();
    }
}

