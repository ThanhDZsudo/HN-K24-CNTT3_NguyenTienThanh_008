package Hackathon.Ex03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        int n = sc.nextInt();
        if (n <= 0 || n >= 100) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }
        int[] a = new int[n];
        System.out.println("Nhập vào mảng:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("K = ");
        int K = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == K) {
                    System.out.println("Cặp tìm được: " + a[i] + " và " + a[j]);
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        if (!found) {
            System.out.println("Không tồn tại");
        }
    }
}
