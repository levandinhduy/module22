package quan_ly_sach.entity;

public class SachThamKhao extends Sach{
    private String chuDe;
    private String tenTacGia;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, int giaBan, String chuDe, String tenTacGia) {
        super(maSach, tenSach, giaBan);
        this.chuDe = chuDe;
        this.tenTacGia = tenTacGia;
    }

    public String getChuDe() {
        return chuDe;
    }

    public void setChuDe(String chuDe) {
        this.chuDe = chuDe;
    }

    public String getTenTacGia() {
        return tenTacGia;
    }

    public void setTenTacGia(String tenTacGia) {
        this.tenTacGia = tenTacGia;
    }

    @Override
    public void hienThiThongTin (){
        System.out.println("Mã Sách: " + getMaSach());
        System.out.println("Tên Sách: " + getTenSach());
        System.out.println("Giá Bán: " + getGiaBan());
        System.out.println("Chủ Đề: " + chuDe);
        System.out.println("Tên Tác Giả: " + tenTacGia);
    }

}
