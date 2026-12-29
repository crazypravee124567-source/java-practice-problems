package com.javapractice;

public class palindromeCheck {
    public class Palindrome {
        public static void main(String[] args) {
            String word = "madam";
            int left = 0;                    // first letter
            int right = word.length() - 1;   // last letter
            boolean isPalindrome = true;

            while (left < right) {
                if (word.charAt(left) != word.charAt(right)) {
                    isPalindrome = false;
                    break;                   // no need to check further
                }
                left++;
                right--;
            }
            System.out.println(isPalindrome ? "Palindrome" : "Not palindrome");
        }
    }
}
