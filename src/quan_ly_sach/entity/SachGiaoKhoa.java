package quan_ly_sach.entity;

public class SachGiaoKhoa extends Sach{
    private String monHoc;
    private int khoiLop;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, int giaBan, String moHoc, int khoiLop) {
        super(maSach, tenSach, giaBan);
        this.monHoc = moHoc;
        this.khoiLop = khoiLop;
    }

    public String getMonHoc() {
        return monHoc;
    }

    public void setMonHoc(String monHoc) {
        this.monHoc = monHoc;
    }

    public int getKhoiLop() {
        return khoiLop;
    }

    public void setKhoiLop(int khoiLop) {
        this.khoiLop = khoiLop;
    }

    @Override
    public void hienThiThongTin (){
        System.out.println("Mã Sách: " + getMaSach());
        System.out.println("Tên Sách: " + getTenSach());
        System.out.println("Giá Bán: " + getGiaBan());
        System.out.println("Môn Học: " + monHoc);
        System.out.println("Khối Lớp: " + khoiLop);
    }


}
