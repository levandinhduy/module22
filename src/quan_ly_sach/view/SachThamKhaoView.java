package quan_ly_sach.view;

import quan_ly_sach.entity.SachThamKhao;
import quan_ly_sach.service.ISachThamKhaoService;
import java.util.List;
import java.util.Scanner;

public class SachThamKhaoView {

    private final Scanner sc = new Scanner(System.in);
    private final ISachThamKhaoService sachService;

    public SachThamKhaoView(ISachThamKhaoService sachService) {
        this.sachService = sachService;
    }

    public void showMenu() {
        boolean check = true;

        while (check) {
            System.out.println("---- QUAN LY SACH THAM KHAO ----"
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
                    List<SachThamKhao> ds = sachService.getAll();

                    if (ds.isEmpty()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        for (SachThamKhao sach : ds) {
                            System.out.println(sach);
                        }
                    }
                    break;
                }

                case 2: {
                    SachThamKhao sach = inputSach();

                    if (sachService.add(sach)) {
                        System.out.println("Them thanh cong!");
                    } else {
                        System.out.println("Ma sach da ton tai hoac du lieu khong hop le!");
                    }
                    break;
                }

                case 3: {
                    String maSach = inputMaSach();
                    SachThamKhao sach = sachService.findByMaSach(maSach);

                    if (sach == null) {
                        System.out.println("Khong tim thay sach!");
                    } else {
                        System.out.println(sach);
                    }
                    break;
                }

                case 4: {
                    String maSach = inputMaSach();

                    SachThamKhao sach = sachService.findByMaSach(maSach);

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

    private SachThamKhao inputSach() {
        SachThamKhao sach = new SachThamKhao();

        sach.setMaSach(inputMaSach());

        System.out.print("Nhap ten sach: ");
        sach.setTenSach(sc.nextLine().trim());

        sach.setGiaBan(inputDouble("Nhap gia ban: "));

        System.out.print("Nhap chu de: ");
        sach.setChuDe(sc.nextLine().trim());

        System.out.print("Nhap tac gia: ");
        sach.setTenTacGia(sc.nextLine().trim());

        return sach;
    }

    private String inputMaSach() {
        System.out.print("Nhap ma sach: ");
        return sc.nextLine().trim();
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
