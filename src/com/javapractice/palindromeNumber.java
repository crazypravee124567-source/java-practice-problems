package com.javapractice;

import java.util.Scanner;

public class palindromeNumber {
   public static void main(String[] args) {


               Scanner sc = new Scanner(System.in);

               int n = sc.nextInt();
               int original = n;
               long reverse = 0;

               while (n > 0) {
                   int rem = n % 10;
                   reverse = reverse * 10 + rem;
                   n = n / 10;
               }

               if (original == reverse) {
                   System.out.println("Palindrome");
               } else {
                   System.out.println("Not a Palindrome");
               }

               sc.close();
           }
       }


