package mvc_phuong_tien.service;

import mvc_phuong_tien.entity.*;
import java.util.ArrayList;

public interface IPhuongTienService {
    void themXeTai(XeTai xe);
    void themOto(Oto xe);
    void themXeMay(XeMay xe);

    ArrayList<XeTai> getXeTai();
    ArrayList<Oto> getOto();
    ArrayList<XeMay> getXeMay();
    ArrayList<HangSanXuat> getHangSanXuat();

    boolean kiemTraBienSo(String bienSo);
    boolean xoaPhuongTien(String bienSo);
}
