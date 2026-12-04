package mvc_phuong_tien.repository;

import mvc_phuong_tien.entity.*;
import java.util.ArrayList;

public class PhuongTienRepository {

    private ArrayList<XeTai> xeTai = new ArrayList<>();
    private ArrayList<Oto> oto = new ArrayList<>();
    private ArrayList<XeMay> xeMay = new ArrayList<>();
    private ArrayList<HangSanXuat> hangSanXuat = new ArrayList<>();

    public PhuongTienRepository() {
        hangSanXuat.add(new HangSanXuat("HSX-001", "Yamaha", "Nhat Ban"));
        hangSanXuat.add(new HangSanXuat("HSX-002", "Honda", "Nhat Ban"));
        hangSanXuat.add(new HangSanXuat("HSX-003", "Dongfeng", "Trung Quoc"));
        hangSanXuat.add(new HangSanXuat("HSX-004", "Huyndai", "Han Quoc"));
        hangSanXuat.add(new HangSanXuat("HSX-005", "Ford", "My"));
        hangSanXuat.add(new HangSanXuat("HSX-006", "Toyota", "Nhat Ban"));
        hangSanXuat.add(new HangSanXuat("HSX-007", "Hino", "Nhat Ban"));
    }

    public ArrayList<XeTai> getXeTai() {
        return xeTai;
    }

    public ArrayList<Oto> getOto() {
        return oto;
    }

    public ArrayList<XeMay> getXeMay() {
        return xeMay;
    }

    public ArrayList<HangSanXuat> getHangSanXuat() {
        return hangSanXuat;
    }

    public void themXeTai(XeTai xe) {
        xeTai.add(xe);
    }

    public void themOto(Oto xe) {
        oto.add(xe);
    }

    public void themXeMay(XeMay xe) {
        xeMay.add(xe);
    }

    public boolean xoaPhuongTien(String bienSo) {
        for (int i = 0; i < xeTai.size(); i++) {
            if (xeTai.get(i).getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                xeTai.remove(i);
                return true;
            }
        }

        for (int i = 0; i < oto.size(); i++) {
            if (oto.get(i).getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                oto.remove(i);
                return true;
            }
        }

        for (int i = 0; i < xeMay.size(); i++) {
            if (xeMay.get(i).getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                xeMay.remove(i);
                return true;
            }
        }

        return false;
    }

    public boolean kiemTraBienSo(String bienSo) {
        for (XeTai xe : xeTai) {
            if (xe.getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                return true;
            }
        }

        for (Oto xe : oto) {
            if (xe.getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                return true;
            }
        }

        for (XeMay xe : xeMay) {
            if (xe.getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                return true;
            }
        }

        return false;
    }
}