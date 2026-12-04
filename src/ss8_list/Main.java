package ss8_list;

import java.util.Scanner;

public class Main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            QuanLySanPham ql = new QuanLySanPham();

            int chon;

            do {
                System.out.println("\n===== QUAN LY SAN PHAM =====");
                System.out.println("1. Them san pham");
                System.out.println("2. Sua san pham");
                System.out.println("3. Xoa san pham");
                System.out.println("4. Hien thi danh sach");
                System.out.println("5. Tim kiem theo ten");
                System.out.println("6. Sap xep tang dan theo gia");
                System.out.println("7. Sap xep giam dan theo gia");
                System.out.println("0. Thoat");
                System.out.print("Nhap lua chon: ");

                chon = sc.nextInt();
                sc.nextLine();

                switch (chon) {
                    case 1:
                        System.out.print("Nhap ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nhap ten: ");
                        String ten = sc.nextLine();

                        System.out.print("Nhap gia: ");
                        double gia = sc.nextDouble();

                        ql.them(new SanPham(id, ten, gia));
                        break;

                    case 2:
                        System.out.print("Nhap ID can sua: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nhap ten moi: ");
                        ten = sc.nextLine();

                        System.out.print("Nhap gia moi: ");
                        gia = sc.nextDouble();

                        ql.sua(id, ten, gia);
                        break;

                    case 3:
                        System.out.print("Nhap ID can xoa: ");
                        id = sc.nextInt();

                        ql.xoa(id);
                        break;

                    case 4:
                        ql.hienThi();
                        break;

                    case 5:
                        System.out.print("Nhap ten can tim: ");
                        ten = sc.nextLine();

                        ql.timKiem(ten);
                        break;

                    case 6:
                        ql.sapXepTang();
                        ql.hienThi();
                        break;

                    case 7:
                        ql.sapXepGiam();
                        ql.hienThi();
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } while (chon != 0);

            sc.close();
        }
}
