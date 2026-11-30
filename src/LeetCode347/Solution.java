package LeetCode347;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * NeetCode #5 | LeetCode 347: Top K Frequent Elements Pattern: Arrays & Hashing | Difficulty:
 * Medium
 *
 * <p>Approach hint: Count frequencies, then bucket-sort by count (or min-heap of size k). Avoid
 * full sort when possible.
 *
 * <p>Similar problems: - Top K Frequent Words (LC 692) - Kth Largest Element (LC 215)
 *
 * <p>Problem: Given an integer array nums and an integer k, return the k most frequent elements.
 * You may return the answer in any order.
 *
 * <p>Example 1:
 *
 * <p>Input: nums = [1,1,1,2,2,3], k = 2
 *
 * <p>Output: [1,2]
 *
 * <p>Example 2:
 *
 * <p>Input: nums = [1], k = 1
 *
 * <p>Output: [1]
 *
 * <p>Example 3:
 *
 * <p>Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
 *
 * <p>Output: [1,2]
 *
 * <p>Constraints:
 *
 * <p>- 1 <= nums.length <= 10^5
 *
 * <p>- -10^4 <= nums[i] <= 10^4
 *
 * <p>- k is in the range [1, the number of unique elements in the array].
 *
 * <p>- It is guaranteed that the answer is unique.
 *
 * <p>Follow up: Your algorithm's time complexity must be better than O(n log n), where n is the
 * array's size.
 *
 * <p>Link: https://leetcode.com/problems/top-k-frequent-elements/
 */
class Solution {
  public static void main(String[] args) {
    Solution sol = new Solution();
    int[] nums = new int[] {1, 2, 1, 2, 1, 2, 3, 1, 3, 2};
    int k = 2;
    System.out.println(Arrays.toString(sol.topKFrequent(nums, k)));
  }

  public int[] topKFrequent(int[] nums, int k) {
    HashMap<Integer, Integer> numFreq = new HashMap<>();
    for (int num : nums) {
      numFreq.merge(num, 1, Integer::sum);
    }

    PriorityQueue<Num> minHeap = new PriorityQueue<>((a, b) -> a.freq - b.freq);
    for (Map.Entry<Integer, Integer> entry : numFreq.entrySet()) {

      if (minHeap.size() < k) {
        minHeap.add(new Num(entry.getKey(), entry.getValue()));
      } else if (minHeap.peek() != null && minHeap.peek().freq < entry.getValue()) {
        minHeap.poll();
        minHeap.add(new Num(entry.getKey(), entry.getValue()));
      }
    }
    int[] result = new int[k];
    int i = 0;
    while (!minHeap.isEmpty()) {
      result[i++] = minHeap.poll().num;
    }
    return result;
  }

  private static class Num {
    int num;
    int freq;

    public Num(int n, int f) {
      this.num = n;
      this.freq = f;
    }
  }
}
