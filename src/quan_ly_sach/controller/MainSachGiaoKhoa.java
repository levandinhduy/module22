package quan_ly_sach.controller;

import quan_ly_sach.repository.SachGiaoKhoaRepository;
import quan_ly_sach.service.SachGiaoKhoaService;
import quan_ly_sach.view.SachGiaoKhoaView;

public class MainSachGiaoKhoa {

    public static void main(String[] args) {
        new SachGiaoKhoaView(
                new SachGiaoKhoaService(new SachGiaoKhoaRepository())
        ).showMenu();
    }
}