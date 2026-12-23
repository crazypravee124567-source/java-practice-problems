package com.javapractice;

import java.util.Scanner;

public class discount_prize {
   public  static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       double prize=sc.nextDouble();
       double discount=sc.nextDouble();

      double  discount_amount = prize*discount / 100 ;
      double final_prize = prize - discount_amount ;

       System.out.println(final_prize);
       System.out.println(discount_amount);



    }
}
