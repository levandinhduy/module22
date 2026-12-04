package quan_ly_sach.view;

import quan_ly_sach.entity.SachGiaoKhoa;
import quan_ly_sach.service.ISachGiaoKhoaService;
import java.util.List;
import java.util.Scanner;

public class SachGiaoKhoaView {

    private final Scanner sc = new Scanner(System.in);
    private final ISachGiaoKhoaService sachService;

    public SachGiaoKhoaView(ISachGiaoKhoaService sachService) {
        this.sachService = sachService;
    }

    public void showMenu() {
        boolean check = true;

        while (check) {
            System.out.println("---- QUAN LY SACH GIAO KHOA ----"
                    + "\n1. Danh Sach"
                    + "\n2. Them Moi"
                    + "\n3. Tim Sach"
                    + "\n4. Xoa Sach"
                    + "\n5. Thoat");

            System.out.print("Lua chon: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                continue;
            }

            switch (choice) {
                case 1: {
                    List<SachGiaoKhoa> ds = sachService.getAll();

                    if (ds.isEmpty()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        for (SachGiaoKhoa sach : ds) {
                            System.out.println(sach);
                        }
                    }
                    break;
                }

                case 2: {
                    SachGiaoKhoa sach = inputSach();

                    if (sachService.add(sach)) {
                        System.out.println("Them thanh cong!");
                    } else {
                        System.out.println("Ma sach da ton tai hoac du lieu khong hop le!");
                    }
                    break;
                }

                case 3: {
                    String maSach = inputMaSach();
                    SachGiaoKhoa sach = sachService.findByMaSach(maSach);

                    if (sach == null) {
                        System.out.println("Khong tim thay sach!");
                    } else {
                        System.out.println(sach);
                    }
                    break;
                }

                case 4: {
                    String maSach = inputMaSach();

                    SachGiaoKhoa sach = sachService.findByMaSach(maSach);

                    if (sach == null) {
                        System.out.println("Khong tim thay sach de xoa!");
                        break;
                    }

                    System.out.print("Ban co chac chan muon xoa? (Y/N): ");
                    String confirm = sc.nextLine().trim();

                    if (confirm.equalsIgnoreCase("Y")) {
                        if (sachService.removeByMaSach(maSach)) {
                            System.out.println("Xoa thanh cong!");
                        }
                    } else {
                        System.out.println("Da huy thao tac xoa!");
                    }
                    break;
                }

                case 5:
                    check = false;
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }

        System.out.println("---- KET THUC ----");
    }

    private SachGiaoKhoa inputSach() {
        SachGiaoKhoa sach = new SachGiaoKhoa();

        sach.setMaSach(inputMaSach());

        System.out.print("Nhap ten sach: ");
        sach.setTenSach(sc.nextLine().trim());

        sach.setGiaBan(inputDouble("Nhap gia ban: "));

        System.out.print("Nhap mon hoc: ");
        sach.setMonHoc(sc.nextLine().trim());

        sach.setKhoiLop(inputInt("Nhap khoi lop (1-12): "));

        return sach;
    }

    private String inputMaSach() {
        System.out.print("Nhap ma sach: ");
        return sc.nextLine().trim();
    }

    private int inputInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    private double inputDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
            }
        }
    }
}