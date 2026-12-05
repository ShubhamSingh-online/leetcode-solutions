
/*
 * Problem: 125. Valid Palindrome
 * Topic: Strings / Two Pointers
 * File: 0125_Valid_Palindrome.java
 * Language: Java
 */

 /*
  * Problem Statement:
  * Given a string s, determine whether it is a palindrome
  * after converting uppercase letters to lowercase and
  * removing all non-alphanumeric characters.
  *
  * Approach:
  * 1. Initialize two pointers: left and right.
  * 2. Skip non-alphanumeric characters from both ends.
  * 3. Convert both characters to lowercase and compare.
  * 4. If characters differ, return false.
  * 5. Otherwise, move both pointers towards the center.
  * 6. If all characters match, return true.
  *
  * Time Complexity: O(n)
  * Space Complexity: O(1)
  */

class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric characters from left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            // Skip non-alphanumeric characters from right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare characters without considering case
            if (Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

public class _0125_Valid_Palindrome {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";

        Solution solution = new Solution();
        System.out.println(solution.isPalindrome(s));
    }
}
