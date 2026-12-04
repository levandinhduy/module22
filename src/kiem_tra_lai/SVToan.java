
package kiem_tra_lai;

public class SVToan extends SinhVien {
    private double dS;
    private double gT;

    public SVToan() {
    }

    public SVToan(double dS, double gT) {
        this.dS = dS;
        this.gT = gT;
    }

    public SVToan(String tenSV, String maSV, double dS, double gT) {
        super(tenSV, maSV);
        this.dS = dS;
        this.gT = gT;
    }

    public double getdS() {
        return dS;
    }

    public void setdS(double dS) {
        this.dS = dS;
    }

    public double getgT() {
        return gT;
    }

    public void setgT(double gT) {
        this.gT = gT;
    }

    @Override
    public void tinhDTB() {
        setDiemTB((dS + gT) / 2);
    }

    @Override
    public void inThongTin (){
        System.out.println("Điểm Gt" +gT);
        System.out.println("Điểm Ds" +dS);
    }
}
