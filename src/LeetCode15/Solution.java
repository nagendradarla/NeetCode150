package LeetCode15;

import java.util.*;

/**
 * NeetCode #12 | LeetCode 15: 3Sum
 * Pattern: Two Pointers | Difficulty: Medium
 *
 * Approach hint:
 * Sort, fix i, then two-pointer for target -nums[i]. Skip duplicates carefully.
 *
 * Similar problems:
 *   - 3Sum Closest (LC 16)
 *   - 4Sum (LC 18)
 *   - 3Sum With Multiplicity (LC 923)
 *
 * Problem:
 * Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
 *
 * Notice that the solution set must not contain duplicate triplets.
 *
 * Example 1:
 *
 * Input: nums = [-1,0,1,2,-1,-4]
 * Output: [[-1,-1,2],[-1,0,1]]
 * Explanation:
 * nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
 * nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
 * nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
 * The distinct triplets are [-1,0,1] and [-1,-1,2].
 * Notice that the order of the output and the order of the triplets does not matter.
 *
 * Example 2:
 *
 * Input: nums = [0,1,1]
 * Output: []
 * Explanation: The only possible triplet does not sum up to 0.
 *
 * Example 3:
 *
 * Input: nums = [0,0,0]
 * Output: [[0,0,0]]
 * Explanation: The only possible triplet sums up to 0.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 3000
 *
 * - -10^5 <= nums[i] <= 10^5
 *
 * Link: https://leetcode.com/problems/3sum/
 */
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int l = i + 1, r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum < 0) {
                    l++;
                } else if (sum > 0) {
                    r--;
                } else {
                    List<Integer> res = new ArrayList<>();
                    res.add(nums[i]);
                    res.add(nums[l]);
                    res.add(nums[r]);
                    result.add(res);
                    l++;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        runTestCase(new int[] { -1, 0, 1, 2, -1, -4 },
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)));
        runTestCase(new int[] { 0, 1, 1 }, List.of());
        runTestCase(new int[] { 0, 0, 0 }, List.of(List.of(0, 0, 0)));
    }

    private static void runTestCase(int[] nums, List<List<Integer>> expected) {
        Solution sol = new Solution();
        List<List<Integer>> result = sol.threeSum(nums);
        boolean pass = result.equals(expected);
        System.out.println(Arrays.toString(nums) + " -> " + result
                + " | Expected: " + expected
                + " | " + (pass ? "PASS" : "FAIL"));
    }
}
