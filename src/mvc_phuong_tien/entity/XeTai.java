
package mvc_phuong_tien.entity;

public class XeTai extends PhuongTien {
    private double trongTai;

    public XeTai() {
    }

    public XeTai(String bienKiemSoat, HangSanXuat hangSanXuat,
                 int namSanXuat, String chuSoHuu, double trongTai) {
        super(bienKiemSoat, hangSanXuat, namSanXuat, chuSoHuu);
        this.trongTai = trongTai;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Bien kiem soat: " + getBienKiemSoat());
        System.out.println("Hang san xuat: " + getHangSanXuat().getTenHang());
        System.out.println("Nam san xuat: " + getNamSanXuat());
        System.out.println("Chu so huu: " + getChuSoHuu());
        System.out.println("Trong tai: " + trongTai);

    }
}
