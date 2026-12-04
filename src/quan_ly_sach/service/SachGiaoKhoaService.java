package quan_ly_sach.service;

import quan_ly_sach.entity.SachGiaoKhoa;
import quan_ly_sach.repository.ISachGiaoKhoaRepository;
import java.util.List;

public class SachGiaoKhoaService implements ISachGiaoKhoaService {

    private final ISachGiaoKhoaRepository sachGiaoKhoaRepository;

    public SachGiaoKhoaService(ISachGiaoKhoaRepository sachGiaoKhoaRepository) {
        this.sachGiaoKhoaRepository = sachGiaoKhoaRepository;
    }

    @Override
    public List<SachGiaoKhoa> getAll() {
        return sachGiaoKhoaRepository.getAll();
    }

    @Override
    public boolean add(SachGiaoKhoa sach) {
        if (sachGiaoKhoaRepository.findByMaSach(sach.getMaSach()) != null) {
            return false;
        }

        if (sach.getMaSach() == null || !sach.getMaSach().matches("SGK-\\d{3}")) {
            return false;
        }

        if (sach.getTenSach() == null || sach.getTenSach().trim().isEmpty()) {
            return false;
        }

        if (sach.getGiaBan() <= 0 || sach.getMonHoc() == null
                || sach.getMonHoc().trim().isEmpty()) {
            return false;
        }

        if (sach.getKhoiLop() < 1 || sach.getKhoiLop() > 12) {
            return false;
        }

        sachGiaoKhoaRepository.add(sach);
        return true;
    }

    @Override
    public SachGiaoKhoa findByMaSach(String maSach) {
        return sachGiaoKhoaRepository.findByMaSach(maSach);
    }

    @Override
    public boolean removeByMaSach(String maSach) {
        return sachGiaoKhoaRepository.removeByMaSach(maSach);
    }
}
