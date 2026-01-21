package bai9;

import java.util.Scanner;

public class Bai9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số nguyên dương: ");
        int n = sc.nextInt();

        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }

        System.out.println("Số chữ số là: " + count);
    }
}
