package com.javapractice;

public class secondLargestArray {
    public class SecondLargest {
        public static void main(String[] args) {
            int[] nums = {10, 45, 8, 99, 67};
            int largest = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;

            for (int n : nums) {
                if (n > largest) {
                    second = largest;   // old gold becomes silver
                    largest = n;
                } else if (n > second && n != largest) {
                    second = n;         // new silver
                }
            }
            System.out.println("Second largest: " + second);
        }
    }
}
