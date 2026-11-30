
 // Problem: 1838. Frequency of the Most Frequent Element
// Topic: Arrays, Sliding Window, Sorting
// File: 1838_Frequency_of_the_Most_Frequent_Element.java
// Language: Java

import java.util.Arrays;

/*
Problem Statement:
Given an integer array nums and an integer k,
return the maximum possible frequency of an element
after performing at most k increment operations.

Approach:
- Sort the array in ascending order
- Use two pointers: left and right
- Maintain a running sum of the current window
- Treat nums[right] as the target element
- Calculate the operations needed to make every
  element in the window equal to nums[right]
- If operations exceed k:
    - Shrink the window from the left
    - Update the running sum
- Keep updating the maximum window size

Time Complexity: O(n log n)
Space Complexity: O(1) auxiliary space
*/

/*
Note:
The sorting implementation may use additional
internal space depending on the Java runtime.
*/

class Solution {

    public int maxFrequency(int[] nums, int k) {

        Arrays.sort(nums);

        int left = 0;
        long sum = 0;
        int maxFreq = 0;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            while ((long) nums[right] * (right - left + 1) - sum > k) {

                sum -= nums[left];
                left++;
            }

            maxFreq = Math.max(maxFreq, right - left + 1);
        }

        return maxFreq;
    }
}

public class _1838_Frequency_of_the_Most_Frequent_Element {

    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] nums = {1, 2, 4};
        int k = 5;

        int result = obj.maxFrequency(nums, k);

        System.out.println("Maximum Frequency = " + result);
    }
}
