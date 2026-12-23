package com.javapractice;


import java.util.Scanner;

public class calculate_N_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        if (n <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();
            sum = sum + num;
        }

        double average = (double) sum / n;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        sc.close();
    }
}
