package Hackathon.Ex02;

import java.util.Scanner;

public class Part2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        int n = sc.nextInt();
        if (n <= 0 || n >= 100) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

    }
}
