package quan_ly_sach.controller;

import quan_ly_sach.repository.SachThamKhaoRepository;
import quan_ly_sach.service.SachThamKhaoService;
import quan_ly_sach.view.SachThamKhaoView;

public class MainSachThamKhao {

    public static void main(String[] args) {
        new SachThamKhaoView(
                new SachThamKhaoService(new SachThamKhaoRepository())
        ).showMenu();
    }
}