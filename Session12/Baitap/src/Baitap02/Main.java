package Baitap02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập ID bệnh nhân: ");
        int id = sc.nextInt();

        System.out.print("Nhập nhiệt độ: ");
        double temp = sc.nextDouble();

        System.out.print("Nhập nhịp tim: ");
        int heartRate = sc.nextInt();

        boolean result = UpdateVitals.update(id, temp, heartRate);

        if (result) {
            System.out.println("Cập nhật thành công!");
        } else {
            System.out.println("Cập nhật thất bại!");
        }
    }
}