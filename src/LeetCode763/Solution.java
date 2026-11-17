package LeetCode763;

import java.util.*;

/**
 * NeetCode #128 | LeetCode 763: Partition Labels
 * Pattern: Greedy | Difficulty: Medium
 *
 * Approach hint:
 * Last index of each char. Extend partition end; cut when i==end.
 *
 * Similar problems:
 *   - Merge Intervals (LC 56)
 *   - Maximum Length of a Concatenated String (LC 1239)
 *
 * Problem:
 * You are given a string s. We want to partition the string into as many parts as possible so that each letter appears in at most one part. For example, the string "ababcc" can be partitioned into ["abab", "cc"], but partitions such as ["aba", "bcc"] or ["ab", "ab", "cc"] are invalid.
 *
 * Note that the partition is done so that after concatenating all the parts in order, the resultant string should be s.
 *
 * Return a list of integers representing the size of these parts.
 *
 * Example 1:
 *
 * Input: s = "ababcbacadefegdehijhklij"
 * Output: [9,7,8]
 * Explanation:
 * The partition is "ababcbaca", "defegde", "hijhklij".
 * This is a partition so that each letter appears in at most one part.
 * A partition like "ababcbacadefegde", "hijhklij" is incorrect, because it splits s into less parts.
 *
 * Example 2:
 *
 * Input: s = "eccbbbbdec"
 * Output: [10]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of lowercase English letters.
 *
 * Link: https://leetcode.com/problems/partition-labels/
 */

class Solution {
    public List<Integer> partitionLabels(String s) {
        /**
         eg., ababcbacadefegdehijhklij
         Build a HashMap of char and index(here index is the greatest index of the character in the given string)
         Initially start with j=0 & for loop i = 0 to s.length().
         Increment J value if the character can be found later index
         When i = j capture the length as i+1 and add to the result.
         Continue further and add the next lengths until the string is completely traversed
         */
        // HashMap will use O(n) space
        //HashMap<Character, Integer> charMap = new HashMap<Character, Integer>();
        // Use Array of fixed size 26
        int[] charArray = new int[26];
        for (int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            //charMap.put(ch, i);
            charArray[ch-'a'] = i;
        }

        int j=0, length=0;
        List<Integer> result = new ArrayList<Integer>();
        for (int i=0; i<s.length(); i++) {
            length++;
            char ch = s.charAt(i);
            //j = Math.max(j, charMap.get(ch));
            j = Math.max(j, charArray[ch-'a']);
            if (i == j) {
                result.add(length);
                length=0;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        List<Integer> res  = sol.partitionLabels("ababcbacadefegdehijhklij");
        System.out.println(res.size()==3 && res.contains(9) && res.contains(7) && res.contains(8) ? "PASS" : "FAIL");

        res  = sol.partitionLabels("eccbbbbdec");
        System.out.println(res.size()==1 && res.contains(10) ? "PASS" : "FAIL");
    }
}
