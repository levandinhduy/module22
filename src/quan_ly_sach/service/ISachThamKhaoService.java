package quan_ly_sach.service;

import quan_ly_sach.entity.SachThamKhao;
import java.util.List;
public interface ISachThamKhaoService {
    List<SachThamKhao> getAll();

    boolean add(SachThamKhao sach);

    SachThamKhao findByMaSach(String maSach);

    boolean removeByMaSach(String maSach);
}
