package quan_ly_sach.service;

import quan_ly_sach.entity.SachThamKhao;
import quan_ly_sach.repository.ISachThamKhaoRepository;
import java.util.List;

public class SachThamKhaoService implements ISachThamKhaoService {

    private final ISachThamKhaoRepository sachThamKhaoRepository;

    public SachThamKhaoService(ISachThamKhaoRepository sachThamKhaoRepository) {
        this.sachThamKhaoRepository = sachThamKhaoRepository;
    }

    @Override
    public List<SachThamKhao> getAll() {
        return sachThamKhaoRepository.getAll();
    }

    @Override
    public boolean add(SachThamKhao sach) {
        if (sachThamKhaoRepository.findByMaSach(sach.getMaSach()) != null) {
            return false;
        }

        if (sach.getMaSach() == null || !sach.getMaSach().matches("STK-\\d{3}")) {
            return false;
        }

        if (sach.getTenSach() == null || sach.getTenSach().trim().isEmpty()) {
            return false;
        }

        if (sach.getGiaBan() <= 0) {
            return false;
        }

        if (sach.getChuDe() == null || sach.getChuDe().trim().isEmpty()) {
            return false;
        }

        if (sach.getTenTacGia() == null
                || !sach.getTenTacGia().trim().matches("[\\p{L} ]+")) {
            return false;
        }

        sachThamKhaoRepository.add(sach);
        return true;
    }

    @Override
    public SachThamKhao findByMaSach(String maSach) {
        return sachThamKhaoRepository.findByMaSach(maSach);
    }

    @Override
    public boolean removeByMaSach(String maSach) {
        return sachThamKhaoRepository.removeByMaSach(maSach);
    }
}
