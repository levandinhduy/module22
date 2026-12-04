
package mvc_phuong_tien.entity;

public class XeMay extends PhuongTien {
    private double congSuat;

    public XeMay() {
    }

    public XeMay(String bienKiemSoat, HangSanXuat hangSanXuat,
                 int namSanXuat, String chuSoHuu, double congSuat) {
        super(bienKiemSoat, hangSanXuat, namSanXuat, chuSoHuu);
        this.congSuat = congSuat;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Bien kiem soat: " + getBienKiemSoat());
        System.out.println("Hang san xuat: " + getHangSanXuat().getTenHang());
        System.out.println("Nam san xuat: " + getNamSanXuat());
        System.out.println("Chu so huu: " + getChuSoHuu());
        System.out.println("Cong suat: " + congSuat);

    }
}
