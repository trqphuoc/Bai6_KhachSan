package com.mycompany.bai6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KhachSan_331 {
    private List<ThuePhong_331> danhSachKhachTro_331;
    private Scanner scanner_331;

    public KhachSan_331() {
        this.danhSachKhachTro_331 = new ArrayList<>();
        this.scanner_331 = new Scanner(System.in);
    }
    
    public void nhapDanhSach_331() {
        System.out.print("Nhập số khách trọ (n): ");
        int n_331 = scanner_331.nextInt();
        scanner_331.nextLine();
        for (int i = 0; i < n_331; i++) {
            System.out.println("Nhập thông tin khách trọ thứ " + (i + 1) + ":");
            ThuePhong_331 thuePhong_331 = new ThuePhong_331();
            thuePhong_331.nhapThongTin_331(scanner_331);
            danhSachKhachTro_331.add(thuePhong_331);
        }
    }
    
    public void hienThiDanhSach_331() {
        if (danhSachKhachTro_331.isEmpty()) {
            System.out.println("Danh sách khách trọ trống!");
            return;
        }
        System.out.println("\n--- DANH SÁCH KHÁCH HÀNG ĐANG TRỌ ---");
        for (ThuePhong_331 thuePhong_331 : danhSachKhachTro_331) {
            thuePhong_331.hienThiThongTin_331();
            System.out.println("--------------------");
        }
    }
    
    public void xoaKhachTro_331() {
        System.out.print("Nhập số CMND của khách cần xóa: ");
        String soCMND_331 = scanner_331.nextLine();
        
        boolean daXoa_331 = false;
        for (int i = 0; i < danhSachKhachTro_331.size(); i++) {
            if (danhSachKhachTro_331.get(i).getKhach_331().getSoCMND_331().equals(soCMND_331)) {
                danhSachKhachTro_331.remove(i);
                System.out.println("Đã xóa thông tin khách trọ có số CMND " + soCMND_331);
                daXoa_331 = true;
                break;
            }
        }
        if (!daXoa_331) {
            System.out.println("Không tìm thấy khách trọ có số CMND " + soCMND_331);
        }
    }
    
    public void tinhTienThanhToan_331() {
        System.out.print("Nhập số CMND của khách cần tính tiền: ");
        String soCMND_331 = scanner_331.nextLine();
        
        boolean timThay_331 = false;
        for (ThuePhong_331 thuePhong_331 : danhSachKhachTro_331) {
            if (thuePhong_331.getKhach_331().getSoCMND_331().equals(soCMND_331)) {
                double tongTien_331 = thuePhong_331.getSoNgayTro_331() * thuePhong_331.getGiaPhong_331();
                System.out.println("Số tiền cần phải trả của khách hàng " + thuePhong_331.getKhach_331().getHoTen_331() + " là: " + tongTien_331 + " VND");
                timThay_331 = true;
                break;
            }
        }
        if (!timThay_331) {
            System.out.println("Không tìm thấy khách trọ có số CMND " + soCMND_331);
        }
    }
}