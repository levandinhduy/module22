package quan_ly_sach.service;

import quan_ly_sach.entity.SachGiaoKhoa;
import java.util.List;

public interface ISachGiaoKhoaService {

    List<SachGiaoKhoa> getAll();

    boolean add(SachGiaoKhoa sach);

    SachGiaoKhoa findByMaSach(String maSach);

    boolean removeByMaSach(String maSach);
}

