package Baitap03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập ID phẫu thuật: ");
        int id = sc.nextInt();

        SurgeryService.getSurgeryFee(id);
    }
}