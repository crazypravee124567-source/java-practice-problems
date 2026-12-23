package com.javapractice;

import java.util.Scanner;

public class Distance_between_two_points {
   public static void main(String[] args) {

       Scanner sc=new Scanner(System.in);
       int x1=sc.nextInt();
       int y1=sc.nextInt();
       int x2=sc.nextInt();
       int y2=sc.nextInt();

       double dx = x2-x1;
       double dy = y2-y1;

      double distance= Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
       System.out.println(distance);




    }
}
