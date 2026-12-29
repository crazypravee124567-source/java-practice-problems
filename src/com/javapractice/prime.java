package com.javapractice;

public class prime {
    public class PrimeCheck {
        public static void main(String[] args) {
            int n = 29;
            boolean isPrime = n > 1;           // 0 and 1 are not prime
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {              // found a factor
                    isPrime = false;
                    break;
                }
            }
            System.out.println(isPrime ? "Prime" : "Not prime");
        }
    }
}
