package com.javapractice;

public class fi {
    public class Fibonacci {
        public static void main(String[] args) {
            int a = 0, b = 1;
            for (int i = 0; i < 8; i++) {
                System.out.print(a + " ");
                int next = a + b;  // work out the next number first
                a = b;             // then shift both forward
                b = next;
            }
        }
    }
}
