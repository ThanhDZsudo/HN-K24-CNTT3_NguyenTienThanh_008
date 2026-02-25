package Hackathon.Ex01;

import java.util.Scanner;

public class Part1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Lỗi: Không nhập nội dung");
            return;
        }
        int letter = 0;
        int digit = 0;
        int special = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isLetter(c)) {
                letter++;
            } else if (Character.isDigit(c)) {
                digit++;
            } else {
                special++;
            }
        }

        System.out.println("Số chữ cái: " + letter);
        System.out.println("Số chữ số: " + digit);
        System.out.println("Ký tự đặc biệt: " + special);
    }
}