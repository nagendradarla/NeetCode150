package LeetCode57;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * NeetCode #130 | LeetCode 57: Insert Interval Pattern: Intervals | Difficulty: Medium
 *
 * <p>Approach hint: Add all before; merge overlaps with newInterval; append rest.
 *
 * <p>Similar problems: - Merge Intervals (LC 56) - My Calendar I (LC 729)
 *
 * <p>Problem: You are given an array of non-overlapping intervals intervals where intervals[i] =
 * [starti, endi] represent the start and the end of the i^th interval and intervals is sorted in
 * ascending order by starti. You are also given an interval newInterval = [start, end] that
 * represents the start and end of another interval.
 *
 * <p>Two intervals are considered overlapping if they share at least one point.
 *
 * <p>Insert newInterval into intervals such that intervals is still sorted in ascending order by
 * starti and intervals still does not have any overlapping intervals (merge overlapping intervals
 * if necessary).
 *
 * <p>Return intervals after the insertion.
 *
 * <p>Note that you don't need to modify intervals in-place. You can make a new array and return it.
 *
 * <p>Example 1:
 *
 * <p>Input: intervals = [[1,3],[6,9]], newInterval = [2,5] Output: [[1,5],[6,9]]
 *
 * <p>Example 2:
 *
 * <p>Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8] Output:
 * [[1,2],[3,10],[12,16]] Explanation: Because the new interval [4,8] overlaps with
 * [3,5],[6,7],[8,10].
 *
 * <p>Constraints:
 *
 * <p>- 0 <= intervals.length <= 10^4
 *
 * <p>- intervals[i].length == 2
 *
 * <p>- 0 <= starti <= endi <= 10^5
 *
 * <p>- intervals is sorted by starti in ascending order.
 *
 * <p>- newInterval.length == 2
 *
 * <p>- 0 <= start <= end <= 10^5
 *
 * <p>Link: https://leetcode.com/problems/insert-interval/
 */
class Solution {
  public static void main(String[] args) {
    Solution sol = new Solution();
    int[] passed = {0};
    int[] total = {0};

    // LeetCode examples
    check(sol, "Example 1: overlaps one interval",
        new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5},
        new int[][] {{1, 5}, {6, 9}}, passed, total);
    check(sol, "Example 2: merges three intervals",
        new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[] {4, 8},
        new int[][] {{1, 2}, {3, 10}, {12, 16}}, passed, total);

    // Empty / no overlap
    check(sol, "Empty intervals",
        new int[][] {}, new int[] {5, 7},
        new int[][] {{5, 7}}, passed, total);
    check(sol, "Insert before all",
        new int[][] {{3, 5}, {7, 9}}, new int[] {0, 1},
        new int[][] {{0, 1}, {3, 5}, {7, 9}}, passed, total);
    check(sol, "Insert after all",
        new int[][] {{1, 2}, {3, 4}}, new int[] {6, 8},
        new int[][] {{1, 2}, {3, 4}, {6, 8}}, passed, total);
    check(sol, "Insert into gap without overlap",
        new int[][] {{1, 2}, {6, 7}}, new int[] {3, 4},
        new int[][] {{1, 2}, {3, 4}, {6, 7}}, passed, total);

    // Touching endpoints count as overlap
    check(sol, "New start touches previous end",
        new int[][] {{1, 2}, {5, 6}}, new int[] {2, 3},
        new int[][] {{1, 3}, {5, 6}}, passed, total);
    check(sol, "New end touches next start",
        new int[][] {{1, 2}, {5, 6}}, new int[] {3, 5},
        new int[][] {{1, 2}, {3, 6}}, passed, total);
    check(sol, "Bridges two intervals by touching both",
        new int[][] {{1, 2}, {4, 5}}, new int[] {2, 4},
        new int[][] {{1, 5}}, passed, total);
    check(sol, "Touches start of single interval",
        new int[][] {{3, 5}}, new int[] {1, 3},
        new int[][] {{1, 5}}, passed, total);

    // Containment
    check(sol, "New interval covers all",
        new int[][] {{2, 3}, {4, 5}, {6, 7}}, new int[] {1, 10},
        new int[][] {{1, 10}}, passed, total);
    check(sol, "New interval inside existing",
        new int[][] {{1, 10}}, new int[] {3, 4},
        new int[][] {{1, 10}}, passed, total);
    check(sol, "Identical interval",
        new int[][] {{1, 5}}, new int[] {1, 5},
        new int[][] {{1, 5}}, passed, total);

    // Point intervals and bounds
    check(sol, "Point interval in gap",
        new int[][] {{1, 2}, {4, 5}}, new int[] {3, 3},
        new int[][] {{1, 2}, {3, 3}, {4, 5}}, passed, total);
    check(sol, "Point interval at zero extended",
        new int[][] {{0, 0}, {2, 3}}, new int[] {0, 1},
        new int[][] {{0, 1}, {2, 3}}, passed, total);
    check(sol, "Upper bound point on existing end",
        new int[][] {{0, 100000}}, new int[] {100000, 100000},
        new int[][] {{0, 100000}}, passed, total);

    System.out.println("\n" + passed[0] + "/" + total[0] + " tests passed");
  }

  private static void check(Solution sol, String name, int[][] intervals, int[] newInterval,
      int[][] expected, int[] passed, int[] total) {
    total[0]++;
    String inputBefore = Arrays.deepToString(intervals) + " + " + Arrays.toString(newInterval);
    int[][] actual = sol.insert(intervals, newInterval);
    String inputAfter = Arrays.deepToString(intervals) + " + " + Arrays.toString(newInterval);
    if (!Arrays.deepEquals(expected, actual)) {
      System.out.println("FAIL  " + name + ": input " + inputBefore
          + " expected " + Arrays.deepToString(expected)
          + " got " + Arrays.deepToString(actual));
    } else if (!inputBefore.equals(inputAfter)) {
      System.out.println("FAIL  " + name + ": input was modified to " + inputAfter);
    } else {
      passed[0]++;
      System.out.println("PASS  " + name);
    }
  }

  public int[][] insert(int[][] intervals, int[] newInterval) {
    List<int[]> result = new ArrayList<int[]>();
    int start = newInterval[0];
    int end = newInterval[1];
    int i = 0, n = intervals.length;
    while (i < n && intervals[i][1] < start) {
      result.add(intervals[i]);
      i++;
    }

    while (i < n && intervals[i][0] <= end) {
      start = Math.min(intervals[i][0], start);
      end = Math.max(intervals[i][1], end);
      i++;
    }
    result.add(new int[] {start, end});
    while (i < n) {
      result.add(intervals[i]);
      i++;
    }
    return result.toArray(new int[0][]);
  }
}

/*
[[1,3],[6,9]]
newInterval = [2,5]
result = [[1,5],[6,9]]

[[1,2],[3,5],[6,7],[8,10],[12,16]]
newInterval = [4,8]
[[1,2],[3,10],12,16]
*/
