
package mvc_phuong_tien.entity;

public class Oto extends PhuongTien {
    private String kieuXe;
    private int soChoNgoi;

    public Oto() {
    }

    public Oto(String bienKiemSoat, HangSanXuat hangSanXuat,
               int namSanXuat, String chuSoHuu,
               String kieuXe, int soChoNgoi) {
        super(bienKiemSoat, hangSanXuat, namSanXuat, chuSoHuu);
        this.kieuXe = kieuXe;
        this.soChoNgoi = soChoNgoi;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Bien kiem soat: " + getBienKiemSoat());
        System.out.println("Hang san xuat: " + getHangSanXuat().getTenHang());
        System.out.println("Nam san xuat: " + getNamSanXuat());
        System.out.println("Chu so huu: " + getChuSoHuu());
        System.out.println("Kieu xe: " + kieuXe);
        System.out.println("So cho ngoi: " + soChoNgoi);

    }
}

