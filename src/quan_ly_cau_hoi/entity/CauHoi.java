package quan_ly_cau_hoi.entity;

public class CauHoi {
    private String maCauHoi;
    private String noiDung;
    private int id;
    private String doKho;

    public CauHoi() {
    }

    public CauHoi(String maCauHoi, String noiDung) {
        this.maCauHoi = maCauHoi;
        this.noiDung = noiDung;
    }

    public String getMaCauHoi() {
        return maCauHoi;
    }

    public void setMaCauHoi(String maCauHoi) {
        this.maCauHoi = maCauHoi;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    @Override
    public String toString() {
        return "CauHoi{" +
                "maCauHoi='" + maCauHoi + '\'' +
                ", noiDung='" + noiDung + '\'' +
                '}';
    }
}
