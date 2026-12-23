package com.javapractice;

import java.util.Scanner;

public class Commission_percentage {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        double total_sales = sc.nextDouble();
        double commission = sc.nextDouble();

        double commission_percentage = (commission/total_sales) * 100;

        System.out.println("Your commission is: "+commission_percentage);



    }
}
