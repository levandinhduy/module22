
package mvc_phuong_tien.controller;

import mvc_phuong_tien.entity.*;
import mvc_phuong_tien.service.*;
import mvc_phuong_tien.view.PhuongTienView;

public class PhuongTienController {

    private IPhuongTienService service = new PhuongTienService();
    private PhuongTienView view = new PhuongTienView();

    public void chayChuongTrinh() {
        int chon;

        do {
            chon = view.menuChinh();

            switch (chon) {
                case 1:
                    themPhuongTien();
                    break;

                case 2:
                    hienThiPhuongTien();
                    break;

                case 3:
                    xoaPhuongTien();
                    break;

                case 4:
                    view.thongBao("Da thoat chuong trinh!");
                    break;

                default:
                    view.thongBao("Lua chon khong hop le!");
            }

        } while (chon != 4);
    }

    public void themPhuongTien() {
        int chon = view.menuThem();

        if (chon < 1 || chon > 3) {
            view.thongBao("Lua chon khong hop le!");
            return;
        }

        String bienSo = view.nhapChuoi("Nhap bien kiem soat: ");

        HangSanXuat hang = view.chonHang(service.getHangSanXuat());

        System.out.print("Nhap nam san xuat: ");
        int nam = view.nhapSoNguyen();

        String chuSoHuu = view.nhapChuoi("Nhap chu so huu: ");

        switch (chon) {
            case 1:
                System.out.print("Nhap trong tai: ");
                double trongTai = view.nhapSoThuc();

                XeTai xeTai = new XeTai(
                        bienSo, hang, nam, chuSoHuu, trongTai
                );

                service.themXeTai(xeTai);
                view.thongBao("Them xe tai thanh cong!");
                break;

            case 2:
                String kieuXe = view.nhapChuoi(
                        "Nhap kieu xe (Du lich/Xe khach): "
                );

                System.out.print("Nhap so cho ngoi: ");
                int soCho = view.nhapSoNguyen();

                Oto oto = new Oto(
                        bienSo, hang, nam, chuSoHuu, kieuXe, soCho
                );

                service.themOto(oto);
                view.thongBao("Them oto thanh cong!");
                break;

            case 3:
                System.out.print("Nhap cong suat: ");
                double congSuat = view.nhapSoThuc();

                XeMay xeMay = new XeMay(
                        bienSo, hang, nam, chuSoHuu, congSuat
                );

                service.themXeMay(xeMay);
                view.thongBao("Them xe may thanh cong!");
                break;
        }
    }

    public void hienThiPhuongTien() {
        int chon = view.menuHienThi();

        switch (chon) {
            case 1:
                if (service.getXeTai().isEmpty()) {
                    view.thongBao("Danh sach xe tai rong!");
                } else {
                    for (XeTai xe : service.getXeTai()) {
                        xe.hienThiThongTin();
                    }
                }
                break;

            case 2:
                if (service.getOto().isEmpty()) {
                    view.thongBao("Danh sach oto rong!");
                } else {
                    for (Oto xe : service.getOto()) {
                        xe.hienThiThongTin();
                    }
                }
                break;

            case 3:
                if (service.getXeMay().isEmpty()) {
                    view.thongBao("Danh sach xe may rong!");
                } else {
                    for (XeMay xe : service.getXeMay()) {
                        xe.hienThiThongTin();
                    }
                }
                break;

            default:
                view.thongBao("Lua chon khong hop le!");
        }
    }

    public void xoaPhuongTien() {
        String bienSo = view.nhapChuoi(
                "Nhap bien kiem soat can xoa: "
        );

        if (!service.kiemTraBienSo(bienSo)) {
            view.thongBao("Khong tim thay phuong tien!");
            return;
        }

        if (view.xacNhanXoa()) {
            service.xoaPhuongTien(bienSo);
            view.thongBao("Da xoa thanh cong!");
        } else {
            view.thongBao("Da huy thao tac xoa!");
        }

        view.nhanEnter();
    }
}

