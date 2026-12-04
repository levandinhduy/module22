package quan_ly_sach.controller;

import quan_ly_sach.view.SachGiaoKhoaView;
import quan_ly_sach.view.SachThamKhaoView;
import quan_ly_sach.repository.SachGiaoKhoaRepository;
import quan_ly_sach.repository.SachThamKhaoRepository;
import quan_ly_sach.service.SachGiaoKhoaService;
import quan_ly_sach.service.SachThamKhaoService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SachGiaoKhoaView sachGiaoKhoaView = new SachGiaoKhoaView(
                new SachGiaoKhoaService(new SachGiaoKhoaRepository()));

        SachThamKhaoView sachThamKhaoView = new SachThamKhaoView(
                new SachThamKhaoService(new SachThamKhaoRepository()));

        boolean check = true;

        while (check) {
            System.out.println("---- QUAN LY SACH ----"
                    + "\n1. Quan ly Sach Giao Khoa"
                    + "\n2. Quan ly Sach Tham Khao"
                    + "\n0. Thoat");

            System.out.print("Lua chon: ");
            String input = sc.nextLine().trim();

            switch (input) {
                case "1":
                    sachGiaoKhoaView.showMenu();
                    break;

                case "2":
                    sachThamKhaoView.showMenu();
                    break;

                case "0":
                    check = false;
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }

        System.out.println("---- KET THUC CHUONG TRINH ----");
    }
}