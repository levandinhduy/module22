
package mvc_phuong_tien.service;

import mvc_phuong_tien.entity.*;
import mvc_phuong_tien.repository.PhuongTienRepository;

import java.util.ArrayList;

public class PhuongTienService implements IPhuongTienService {

    private PhuongTienRepository repository = new PhuongTienRepository();

    @Override
    public void themXeTai(XeTai xe) {
        repository.themXeTai(xe);
    }

    @Override
    public void themOto(Oto xe) {
        repository.themOto(xe);
    }

    @Override
    public void themXeMay(XeMay xe) {
        repository.themXeMay(xe);
    }

    @Override
    public ArrayList<XeTai> getXeTai() {
        return repository.getXeTai();
    }

    @Override
    public ArrayList<Oto> getOto() {
        return repository.getOto();
    }

    @Override
    public ArrayList<XeMay> getXeMay() {
        return repository.getXeMay();
    }

    @Override
    public ArrayList<HangSanXuat> getHangSanXuat() {
        return repository.getHangSanXuat();
    }

    @Override
    public boolean kiemTraBienSo(String bienSo) {
        return repository.kiemTraBienSo(bienSo);
    }

    @Override
    public boolean xoaPhuongTien(String bienSo) {
        return repository.xoaPhuongTien(bienSo);
    }
}
