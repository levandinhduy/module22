package kiem_tra_lai;

public class SVCNTT extends SinhVien{
    private double diemOOP;
    private double diemOOPTH;
    private double diemDatabase;
    private double diemDatabaseTH;

    public SVCNTT() {
    }

    public SVCNTT(double diemOOP, double diemOOPTH, double diemDatabase, double diemDatabaseTH) {
        this.diemOOP = diemOOP;
        this.diemOOPTH = diemOOPTH;
        this.diemDatabase = diemDatabase;
        this.diemDatabaseTH = diemDatabaseTH;
    }

    public SVCNTT(String tenSV, String maSV, double diemOOP, double diemOOPTH, double diemDatabase, double diemDatabaseTH) {
        super(tenSV, maSV);
        this.diemOOP = diemOOP;
        this.diemOOPTH = diemOOPTH;
        this.diemDatabase = diemDatabase;
        this.diemDatabaseTH = diemDatabaseTH;
    }

    public double getDiemOOP() {
        return diemOOP;
    }

    public void setDiemOOP(double diemOOP) {
        this.diemOOP = diemOOP;
    }

    public double getDiemOOPTH() {
        return diemOOPTH;
    }

    public void setDiemOOPTH(double diemOOPTH) {
        this.diemOOPTH = diemOOPTH;
    }

    public double getDiemDatabase() {
        return diemDatabase;
    }

    public void setDiemDatabase(double diemDatabase) {
        this.diemDatabase = diemDatabase;
    }

    public double getDiemDatabaseTH() {
        return diemDatabaseTH;
    }

    public void setDiemDatabaseTH(double diemDatabaseTH) {
        this.diemDatabaseTH = diemDatabaseTH;
    }

    @Override
    public void tinhDTB (){
        setDiemTB((diemDatabase + diemOOP + diemDatabaseTH + diemOOPTH) / 4);
    }

    @Override
    public void inThongTin (){
        System.out.println("Điểm OOP" + diemOOP);
        System.out.println("Điểm OOPTH" + diemOOPTH);
        System.out.println("Điểm Database" + diemDatabase);
        System.out.println("Điểm DatabaseTH" + diemDatabaseTH);
    }
}
