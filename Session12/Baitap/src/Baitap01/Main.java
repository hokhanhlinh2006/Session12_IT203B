package Baitap01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập code: ");
        String code = sc.nextLine();

        System.out.print("Nhập pass: ");
        String pass = sc.nextLine();

        if (Login.login(code, pass)) {
            System.out.println("Đăng nhập thành công!");
        } else {
            System.out.println("Sai thông tin!");
        }
    }
}