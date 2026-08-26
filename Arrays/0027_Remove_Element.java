/*
Problem: 27. Remove Element
Difficulty: Easy

Link:
https://leetcode.com/problems/remove-element/

Approach:
- Use two pointers.
- Traverse the array using `i`.
- If the current element is not equal to `val`, place it at `index`.
- Increment `index` after placing a valid element.
- The first `index` elements of the array will contain all elements
  that are not equal to `val`.
- Return `index` as the number of remaining elements.

Time Complexity: O(n)
n = Length of the array

Space Complexity: O(1)
*/

class Solution {
    public int removeElement(int[] nums, int val) {

        int index = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != val) {
                nums[index] = nums[i];
                index++;
            }
        }

        return index;
    }
}
