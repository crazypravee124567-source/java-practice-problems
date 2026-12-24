package com.javapractice;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int original = num;
        int count = 0;
        int sum = 0;
        int temp = num;


        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        while(num > 0) {
          int  digit = num % 10 ;
          sum = sum +(int)Math.pow(digit,count);
          num = num /10 ;

        }

        if(original == sum ){
            System.out.println("armstrong number");
        }
        else {
            System.out.println("not an armstrong number ");
        }











    }
}
