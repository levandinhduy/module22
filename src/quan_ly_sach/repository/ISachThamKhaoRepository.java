package quan_ly_sach.repository;

import quan_ly_sach.entity.SachThamKhao;
import java.util.List;
public interface ISachThamKhaoRepository {

    List<SachThamKhao> getAll();

    void add(SachThamKhao sach);

    SachThamKhao findByMaSach(String maSach);

    boolean removeByMaSach(String maSach);
}