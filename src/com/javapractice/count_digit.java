package com.javapractice;

import java.util.Scanner;

public class count_digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int digit = sc.nextInt();
        int count = 0;

        if (digit == 0) {
            count = 1;
        } else {
            while (digit != 0) {
                digit = digit / 10;
                count++;
            }
        }

        System.out.println("Total digits: " + count);
        sc.close();
    }
}