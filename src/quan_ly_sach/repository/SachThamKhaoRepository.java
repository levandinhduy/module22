package quan_ly_sach.repository;

import quan_ly_sach.entity.SachThamKhao;
import quan_ly_sach.util.ReadAndWriteFile;

import java.util.ArrayList;
import java.util.List;

public class SachThamKhaoRepository implements ISachThamKhaoRepository {

    private final String FILE_PATH = "sach.csv";

    @Override
    public List<SachThamKhao> getAll() {
        List<SachThamKhao> list = new ArrayList<>();

        for (String line : ReadAndWriteFile.readFileCSVToStringList(FILE_PATH)) {
            String[] data = line.split(",", -1);

            if (data.length == 5 && data[0].startsWith("STK-")) {
                SachThamKhao sach = new SachThamKhao();

                sach.setMaSach(data[0]);
                sach.setTenSach(data[1]);
                sach.setGiaBan(Double.parseDouble(data[2]));
                sach.setChuDe(data[3]);
                sach.setTenTacGia(data[4]);

                list.add(sach);
            }
        }

        return list;
    }

    @Override
    public void add(SachThamKhao sach) {
        List<String> list = new ArrayList<>();

        String line = sach.getMaSach() + ","
                + sach.getTenSach() + ","
                + sach.getGiaBan() + ","
                + sach.getChuDe() + ","
                + sach.getTenTacGia();

        list.add(line);

        ReadAndWriteFile.writeStringListToCSVFile(FILE_PATH, list, true);
    }

    @Override
    public SachThamKhao findByMaSach(String maSach) {
        for (SachThamKhao sach : getAll()) {
            if (sach.getMaSach().equalsIgnoreCase(maSach)) {
                return sach;
            }
        }

        return null;
    }

    @Override
    public boolean removeByMaSach(String maSach) {
        List<String> oldList = ReadAndWriteFile.readFileCSVToStringList(FILE_PATH);
        List<String> newList = new ArrayList<>();

        boolean found = false;

        for (String line : oldList) {
            String[] data = line.split(",", -1);

            if (data[0].equalsIgnoreCase(maSach)) {
                found = true;
            } else {
                newList.add(line);
            }
        }

        if (found) {
            ReadAndWriteFile.writeStringListToCSVFile(FILE_PATH, newList, false);
        }

        return found;
    }
}