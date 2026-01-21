package bai5;

import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số a: ");
        int a = sc.nextInt();

        System.out.print("Nhập số b: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " lớn hơn");
        } else if (a < b) {
            System.out.println(b + " lớn hơn");
        } else {
            System.out.println("Hai số bằng nhau");
        }
    }
}
