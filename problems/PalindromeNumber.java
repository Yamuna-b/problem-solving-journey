/*
LeetCode 9. Palindrome Number

Given an integer x, return true if x is a palindrome, and false otherwise.

Example 1:
Input: x = 121
Output: true

Example 2:
Input: x = -121
Output: false

Example 3:
Input: x = 10
Output: false

Approach:
Reverse only the second half of the number.
Then compare it with the remaining first half.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers are not palindromes
        // Numbers ending in 0 are not palindromes, except 0 itself
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        // rev stores the reversed second half of the number
        int rev = 0;

        // Reverse only half of the number
        while (x > rev) {
            int lastDigit = x % 10;
            rev = rev * 10 + lastDigit;
            x = x / 10;
        }

        // Even length: x == rev
        // Odd length: remove the middle digit using rev / 10
        return x == rev || x == rev / 10;
    }
}
