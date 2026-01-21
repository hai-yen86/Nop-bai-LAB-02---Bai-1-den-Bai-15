package bai15;

import java.util.Scanner;

public class Bai15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        double[] scores = new double[n];

        double sum = 0;
        double max = -1;
        int indexMax = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ten sinh vien " + (i + 1) + ": ");
            names[i] = sc.nextLine();

            System.out.print("Diem: ");
            scores[i] = sc.nextDouble();
            sc.nextLine();

            sum += scores[i];

            if (scores[i] > max) {
                max = scores[i];
                indexMax = i;
            }
        }

        double avg = sum / n;
        System.out.println("Diem trung binh: " + avg);
        System.out.println("Sinh viên diem cao nhat: " + names[indexMax] + " (" + max + ")");

        System.out.println("Xep loai:");
        for (int i = 0; i < n; i++) {
            String rank;
            if (scores[i] >= 8.0) rank = "Gioi";
            else if (scores[i] >= 6.5) rank = "Kha";
            else if (scores[i] >= 5.0) rank = "Trung binh";
            else rank = "Yeu";

            System.out.println(names[i] + ": " + rank);
        }
    }
}
