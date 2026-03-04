package Main;

import dao.SinhVienDAO;
import model.SinhVien;
import service.ValidateService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static SinhVienDAO dao = new SinhVienDAO();

    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Xóa sinh viên");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Hiển thị tất cả");
            System.out.println("0. Thoát");

            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    themSV();
                    break;
                case 2:
                    xoaSV();
                    break;
                case 3:
                    suaSV();
                    break;
                case 4:
                    hienThi(dao.getAll());
                    break;
                case 0:
                    return;
            }
        }
    }

    // =========================
    // CÁC HÀM PHẢI ĐẶT NGOÀI main()
    // =========================

    static void hienThi(List<SinhVien> list) {
        for (SinhVien sv : list) {
            System.out.println(sv);
        }
    }

    static void themSV() throws Exception {

        System.out.print("Mã SV: ");
        String ma = sc.nextLine();

        System.out.print("Họ tên: ");
        String ten = ValidateService.chuanHoaTen(sc.nextLine());

        System.out.print("Ngày sinh (yyyy-mm-dd): ");
        LocalDate dob = LocalDate.parse(sc.nextLine());

        System.out.print("Ngành (CNTT/KTPM): ");
        String nganh = sc.nextLine();

        System.out.print("Điểm TB: ");
        double diem = Double.parseDouble(sc.nextLine());

        System.out.print("Lớp SH: ");
        String lop = sc.nextLine();

        if (!ValidateService.isValidDOB(dob) ||
            !ValidateService.isValidDiem(diem) ||
            !ValidateService.isValidNganh(nganh) ||
            !ValidateService.isValidMaSV(ma, nganh)) {

            System.out.println("Dữ liệu không hợp lệ!");
            return;
        }

        dao.them(new SinhVien(ma, ten, dob, nganh, diem, lop));
        System.out.println("Thêm thành công!");
    }

    static void xoaSV() throws Exception {
        System.out.print("Nhập mã SV cần xóa: ");
        String ma = sc.nextLine();

        dao.xoa(ma);
        System.out.println("Xóa thành công!");
    }

    static void suaSV() throws Exception {

        System.out.print("Nhập mã SV cần sửa: ");
        String ma = sc.nextLine();

        System.out.print("Họ tên mới: ");
        String ten = ValidateService.chuanHoaTen(sc.nextLine());

        System.out.print("Ngày sinh (yyyy-mm-dd): ");
        LocalDate dob = LocalDate.parse(sc.nextLine());

        System.out.print("Ngành (CNTT/KTPM): ");
        String nganh = sc.nextLine();

        System.out.print("Điểm TB: ");
        double diem = Double.parseDouble(sc.nextLine());

        System.out.print("Lớp SH: ");
        String lop = sc.nextLine();

        if (!ValidateService.isValidDOB(dob) ||
            !ValidateService.isValidDiem(diem) ||
            !ValidateService.isValidNganh(nganh) ||
            !ValidateService.isValidMaSV(ma, nganh)) {

            System.out.println("Dữ liệu không hợp lệ!");
            return;
        }

        SinhVien sv = new SinhVien(ma, ten, dob, nganh, diem, lop);
        dao.sua(sv);

        System.out.println("Sửa thành công!");
    }
}