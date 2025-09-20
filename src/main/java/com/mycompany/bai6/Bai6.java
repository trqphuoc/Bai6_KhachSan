package com.mycompany.bai6;

import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args) {
        KhachSan_331 quanLyKhachSan_331 = new KhachSan_331();
        Scanner scanner_331 = new Scanner(System.in);
        int luaChon_331 = 0;

        do {
            System.out.println("\n--- MENU KHÁCH SẠN ---");
            System.out.println("1. Nhập thông tin khách trọ");
            System.out.println("2. Hiển thị danh sách khách trọ");
            System.out.println("3. Xóa thông tin khách trọ theo số CMND");
            System.out.println("4. Tính tiền thanh toán cho khách trọ");
            System.out.println("5. Thoát chương trình");
            System.out.print("Nhập lựa chọn của bạn: ");
            luaChon_331 = scanner_331.nextInt();
            scanner_331.nextLine(); // Đọc bỏ dòng trống

            switch (luaChon_331) {
                case 1:
                    quanLyKhachSan_331.nhapDanhSach_331();
                    break;
                case 2:
                    quanLyKhachSan_331.hienThiDanhSach_331();
                    break;
                case 3:
                    quanLyKhachSan_331.xoaKhachTro_331();
                    break;
                case 4:
                    quanLyKhachSan_331.tinhTienThanhToan_331();
                    break;
                case 5:
                    System.out.println("Chương trình kết thúc!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        } while (luaChon_331 != 5);

        scanner_331.close();
    }
}