package quan_ly_sach.repository;

import quan_ly_sach.entity.SachGiaoKhoa;
import java.util.List;

public interface ISachGiaoKhoaRepository {

    List<SachGiaoKhoa> getAll();

    void add(SachGiaoKhoa sach);

    SachGiaoKhoa findByMaSach(String maSach);

    boolean removeByMaSach(String maSach);
}
