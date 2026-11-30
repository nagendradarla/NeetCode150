package LeetCode11;

/**
 * NeetCode #13 | LeetCode 11: Container With Most Water
 * Pattern: Two Pointers | Difficulty: Medium
 *
 * Approach hint:
 * Widen from ends; area = min(h[l],h[r])*(r-l). Move the shorter side inward.
 *
 * Similar problems:
 *   - Trapping Rain Water (LC 42)
 *   - Max Area of Island (LC 695)
 *
 * Problem:
 * You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the i^th line are (i, 0) and (i, height[i]).
 *
 * Find two lines that together with the x-axis form a container, such that the container contains the most water.
 *
 * Return the maximum amount of water a container can store.
 *
 * Notice that you may not slant the container.
 *
 * Example 1:
 *
 * Input: height = [1,8,6,2,5,4,8,3,7]
 * Output: 49
 * Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
 *
 * Example 2:
 *
 * Input: height = [1,1]
 * Output: 1
 *
 * Constraints:
 *
 * - n == height.length
 *
 * - 2 <= n <= 10^5
 *
 * - 0 <= height[i] <= 10^4
 *
 * Link: https://leetcode.com/problems/container-with-most-water/
 */
class Solution {
    public int maxArea(int[] height) {
        /**
        1. Use two pointers i=0, j=n-1
        2. While (i<j) loop through
        3. if heigh[i] < height[j] calculate the area and i++
        4. if heigh[i] > height[j] calculate the area and j--
         */
        int maxArea = 0;
        int i = 0, j = height.length - 1;
        while (i < j) {
            maxArea = Math.max(maxArea, (j - i) * Math.min(height[i], height[j]));
            if (height[i] <= height[j]) {
                i++;
            } else {
                j--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        System.out.println(sol.maxArea(height) == 49 ? "Test passed" : "Test failed");
        int[] height2 = { 1, 1 };
        System.out.println(sol.maxArea(height2) == 1 ? "Test passed" : "Test failed");
        int[] height3 = { 1, 2, 1 };
        System.out.println(sol.maxArea(height3) == 2 ? "Test passed" : "Test failed");
        int[] height4 = { 1, 2, 4, 3 };
        System.out.println(sol.maxArea(height4) == 4 ? "Test passed" : "Test failed");
        int[] height5 = { 1, 2, 4, 3, 5 };
        System.out.println(sol.maxArea(height5) == 9 ? "Test passed" : "Test failed");
    }
}
