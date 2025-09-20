package com.mycompany.bai6;

import java.util.Scanner;

public class Nguoi_331 {
    private String hoTen_331;
    private int ngaySinh_331;
    private String soCMND_331;

    public Nguoi_331() {
    }

    public Nguoi_331(String hoTen_331, int ngaySinh_331, String soCMND_331) {
        this.hoTen_331 = hoTen_331;
        this.ngaySinh_331 = ngaySinh_331;
        this.soCMND_331 = soCMND_331;
    }

    public String getHoTen_331() {
        return hoTen_331;
    }

    public void setHoTen_331(String hoTen_331) {
        this.hoTen_331 = hoTen_331;
    }

    public int getNgaySinh_331() {
        return ngaySinh_331;
    }

    public void setNgaySinh_331(int ngaySinh_331) {
        this.ngaySinh_331 = ngaySinh_331;
    }

    public String getSoCMND_331() {
        return soCMND_331;
    }

    public void setSoCMND_331(String soCMND_331) {
        this.soCMND_331 = soCMND_331;
    }

    public void nhapThongTin_331(Scanner scanner_331) {
        System.out.print("   - Nhập họ và tên: ");
        hoTen_331 = scanner_331.nextLine();
        System.out.print("   - Nhập năm sinh: ");
        ngaySinh_331 = scanner_331.nextInt();
        scanner_331.nextLine();
        System.out.print("   - Nhập số CMND: ");
        soCMND_331 = scanner_331.nextLine();
    }

    public void hienThiThongTin_331() {
        System.out.println("   - Họ và tên: " + hoTen_331);
        System.out.println("   - Năm sinh: " + ngaySinh_331);
        System.out.println("   - Số CMND: " + soCMND_331);
    }
}