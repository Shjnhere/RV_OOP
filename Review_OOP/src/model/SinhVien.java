package model;

import java.time.LocalDate;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private LocalDate ngaySinh;
    private String nganh;
    private double diemTB;
    private String lopSH;

    public SinhVien(String maSV, String hoTen, LocalDate ngaySinh,
                    String nganh, double diemTB, String lopSH) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.nganh = nganh;
        this.diemTB = diemTB;
        this.lopSH = lopSH;
    }

    // getter
    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public LocalDate getNgaySinh() { return ngaySinh; }
    public String getNganh() { return nganh; }
    public double getDiemTB() { return diemTB; }
    public String getLopSH() { return lopSH; }

    @Override
    public String toString() {
        return maSV + " | " + hoTen + " | " + ngaySinh +
               " | " + nganh + " | " + diemTB + " | " + lopSH;
    }
}