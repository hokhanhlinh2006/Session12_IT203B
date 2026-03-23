package BTTH;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== Task 1 =====
        System.out.print("Nhập chuyên khoa: ");
        String specialty = sc.nextLine();

        List<Doctor> list = DoctorService.findDoctorBySpecialty(specialty);

        System.out.println("Danh sách bác sĩ:");
        for (Doctor d : list) {
            System.out.println(d);
        }

        // ===== Task 2 =====
        System.out.print("\nNhập ID cần đổi mật khẩu: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập mật khẩu mới: ");
        String pass = sc.nextLine();

        if (DoctorService.updatePassword(id, pass)) {
            System.out.println("Cập nhật mật khẩu thành công!");
        } else {
            System.out.println("Thất bại!");
        }

        // ===== Task 3 =====
        System.out.print("\nNhập ID tính tiền trực: ");
        int id2 = sc.nextInt();

        double fee = DoctorService.calculateDutyFee(id2);

        System.out.println("Tiền trực ca: " + fee + " VNĐ");
    }
}