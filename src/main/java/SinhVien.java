public class SinhVien {
    String ma;
    String ten;
    int tuoi;
    float diemtrungbinh;
    int hocky;
    String chuyennganh;

    public SinhVien(String ma, String ten, int tuoi, float diemtrungbinh, int hocky, String chuyennganh) {
        this.ma = ma;
        this.ten = ten;
        this.tuoi = tuoi;
        this.diemtrungbinh = diemtrungbinh;
        this.hocky = hocky;
        this.chuyennganh = chuyennganh;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemtrungbinh() {
        return diemtrungbinh;
    }

    public void setDiemtrungbinh(float diemtrungbinh) {
        this.diemtrungbinh = diemtrungbinh;
    }

    public int getHocky() {
        return hocky;
    }

    public void setHocky(int hocky) {
        this.hocky = hocky;
    }

    public String getChuyennganh() {
        return chuyennganh;
    }

    public void setChuyennganh(String chuyennganh) {
        this.chuyennganh = chuyennganh;
    }

}
