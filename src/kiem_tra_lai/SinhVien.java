package kiem_tra_lai;

public abstract class SinhVien {
    private String tenSV;
    private double diemTB;
    private String maSV;
    private String xepLoai;

    public SinhVien() {
    }

    public SinhVien(String tenSV, String maSV) {
        this.tenSV = tenSV;
        this.maSV = maSV;
    }

    public String getTenSV() {
        return tenSV;
    }

    public void setTenSV(String tenSV) {
        this.tenSV = tenSV;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public double getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(double diemTB) {
        this.diemTB = diemTB;
    }

    public void tinhXepLoai (){
        if (diemTB >= 8) {
           xepLoai = "Giỏi";
        }else
        if (diemTB >= 7) {
            xepLoai = "Khá";
        }else
        if (diemTB >= 5) {
            xepLoai = "Trung Bình";
        }else
        if (diemTB < 5) {
                xepLoai = "Yếu";
            }
    }

    public void inThongTin (){
        System.out.println("Mã SV" + maSV);
        System.out.println("Tên SV" +tenSV);
        System.out.println("Điểm TB" +diemTB);
        System.out.println("Xếp Loại" +xepLoai);
    }

    public abstract void tinhDTB();
}
