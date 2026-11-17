package LeetCode1239;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 1239: Maximum Length of a Concatenated String
 * Related / similar problem from today's NeetCode practice.
 * Pattern: Greedy
 *
 * Problem:
 * (description unavailable)
 *
 * Link: https://leetcode.com/problems/maximum-length-of-a-concatenated-string/
 */
class Solution {
    public int maxLength(List<String> arr) {
        /**
         ["un","iq","ue"]
         Step 1: Convert each String into HashSet or BitMask
         Step 2: Use backtracking to find the possible longest concatinated string and return the length
         */
        List<Integer> masks = new ArrayList<Integer>();
        for (String str : arr) {
            int mask = 0;
            boolean hasDuplicate = false;
            for (int i=0; i<str.length(); i++) {
                char ch = str.charAt(i);
                int bit = 1 << (ch-'a');
                if ((mask & bit) != 0) { // the bits should be enclosed in braces as (mask & bit)
                    // If the mask already has the character, so it has duplicate characters
                    hasDuplicate = true;
                    break;
                }
                mask |= bit;
            }
            if (!hasDuplicate) {
                masks.add(mask);
            }
        }
        return backTracking(masks, 0, 0);
    }

    public int backTracking(List<Integer> masks, int index, int currentMask) {
        if (index == masks.size()) {
            return Integer.bitCount(currentMask);
        }

        int newMask = masks.get(index);
        // skip it
        int maxLength = backTracking(masks, index+1, currentMask);

        // consider it
        if ((currentMask & newMask) == 0) { // masks should be in braces (currentMask & newMask)
            // Does not have common characters
            maxLength = Math.max(maxLength, backTracking(masks, index+1, currentMask | newMask));
        }
        return maxLength;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String[] strs = new String[] {"un","iq","ue"};
        System.out.println(sol.maxLength(Arrays.asList(strs)) == 4 ? "PASS" : "FAIL");

        strs = new String[] {"cha","r","act","ers"};
        System.out.println(sol.maxLength(Arrays.asList(strs)) == 6 ? "PASS" : "FAIL");

        strs = new String[] {"abcdefghijklmnopqrstuvwxyz"};
        System.out.println(sol.maxLength(Arrays.asList(strs)) == 26 ? "PASS" : "FAIL");
    }
}
