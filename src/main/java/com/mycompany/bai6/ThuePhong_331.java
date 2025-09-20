package com.mycompany.bai6;

import java.util.Scanner;

public class ThuePhong_331 {
    private int soNgayTro_331;
    private String loaiPhong_331;
    private double giaPhong_331;
    private Nguoi_331 khach_331;

    public ThuePhong_331() {
        this.khach_331 = new Nguoi_331();
    }

    public int getSoNgayTro_331() {
        return soNgayTro_331;
    }

    public void setSoNgayTro_331(int soNgayTro_331) {
        this.soNgayTro_331 = soNgayTro_331;
    }

    public String getLoaiPhong_331() {
        return loaiPhong_331;
    }

    public void setLoaiPhong_331(String loaiPhong_331) {
        this.loaiPhong_331 = loaiPhong_331;
    }

    public double getGiaPhong_331() {
        return giaPhong_331;
    }

    public void setGiaPhong_331(double giaPhong_331) {
        this.giaPhong_331 = giaPhong_331;
    }

    public Nguoi_331 getKhach_331() {
        return khach_331;
    }

    public void setKhach_331(Nguoi_331 khach_331) {
        this.khach_331 = khach_331;
    }
    
    public void nhapThongTin_331(Scanner scanner_331) {
        khach_331.nhapThongTin_331(scanner_331);
        System.out.print("   - Nhập số ngày trọ: ");
        soNgayTro_331 = scanner_331.nextInt();
        scanner_331.nextLine();
        System.out.print("   - Nhập loại phòng: ");
        loaiPhong_331 = scanner_331.nextLine();
        System.out.print("   - Nhập giá phòng: ");
        giaPhong_331 = scanner_331.nextDouble();
        scanner_331.nextLine();
    }
    
    public void hienThiThongTin_331() {
        khach_331.hienThiThongTin_331();
        System.out.println("   - Số ngày trọ: " + soNgayTro_331);
        System.out.println("   - Loại phòng: " + loaiPhong_331);
        System.out.println("   - Giá phòng: " + giaPhong_331);
    }
}