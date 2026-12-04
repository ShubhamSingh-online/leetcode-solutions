
/*
 * Problem: 344. Reverse String
 * Topic: Arrays / Two Pointers
 * File: 0344_Reverse_String.java
 * Language: Java
 */

import java.util.Arrays;

/*
 * Problem Statement:
 * Reverse the given character array in place.
 * Use O(1) extra memory.
 *
 * Approach:
 * 1. Initialize two pointers:
 *    - left at the beginning.
 *    - right at the end.
 * 2. Swap the characters at both positions.
 * 3. Move left forward and right backward.
 * 4. Continue until left >= right.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}

public class _0344_Reverse_String {
    public static void main(String[] args) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};

        Solution solution = new Solution();
        solution.reverseString(s);

        System.out.println(Arrays.toString(s));
    }
}
