package LeetCode206;

/**
 * NeetCode #35 | LeetCode 206: Reverse Linked List Pattern: Linked List | Difficulty: Easy
 *
 * <p>Approach hint: Iterative: prev/curr/next pointers. Or recursive reverse of rest then link.
 *
 * <p>Similar problems: - Reverse Linked List II (LC 92) - Palindrome Linked List (LC 234)
 *
 * <p>Problem: Given the head of a singly linked list, reverse the list, and return the reversed
 * list.
 *
 * <p>Example 1:
 *
 * <p>Input: head = [1,2,3,4,5] Output: [5,4,3,2,1]
 *
 * <p>Example 2:
 *
 * <p>Input: head = [1,2] Output: [2,1]
 *
 * <p>Example 3:
 *
 * <p>Input: head = [] Output: []
 *
 * <p>Constraints:
 *
 * <p>- The number of nodes in the list is the range [0, 5000].
 *
 * <p>- -5000 <= Node.val <= 5000
 *
 * <p>Follow up: A linked list can be reversed either iteratively or recursively. Could you
 * implement both?
 *
 * <p>Link: https://leetcode.com/problems/reverse-linked-list/
 */
class Solution {
  public static void main(String[] args) {
    Solution sol = new Solution();
    int[] passed = {0};
    int[] total = {0};

    // LeetCode examples
    check(sol, "Example 1: odd length", new int[] {1, 2, 3, 4, 5}, passed, total);
    check(sol, "Example 2: two nodes", new int[] {1, 2}, passed, total);
    check(sol, "Example 3: empty list", new int[] {}, passed, total);

    // Edge cases
    check(sol, "Single node", new int[] {7}, passed, total);
    check(sol, "Even length", new int[] {1, 2, 3, 4}, passed, total);
    check(sol, "Three nodes", new int[] {10, 20, 30}, passed, total);
    check(sol, "All duplicates", new int[] {4, 4, 4, 4}, passed, total);
    check(sol, "Palindrome", new int[] {1, 2, 3, 2, 1}, passed, total);
    check(sol, "Negatives and zero", new int[] {-3, 0, -1, 2}, passed, total);
    check(sol, "Value bounds", new int[] {-5000, 5000, 0}, passed, total);
    check(sol, "Already descending", new int[] {5, 4, 3, 2, 1}, passed, total);

    // Max-size list (5000 nodes)
    int[] large = new int[5000];
    for (int i = 0; i < large.length; i++) {
      large[i] = i - 2500;
    }
    check(sol, "Large list (5000 nodes)", large, passed, total);

    // Reversing twice restores the original list
    total[0]++;
    int[] original = {1, 2, 3, 4, 5, 6};
    int[] roundTrip = toArray(sol.reverseList(sol.reverseList(build(original))));
    if (java.util.Arrays.equals(original, roundTrip)) {
      passed[0]++;
      System.out.println("PASS  Double reverse restores original");
    } else {
      System.out.println(
          "FAIL  Double reverse restores original: expected "
              + java.util.Arrays.toString(original)
              + " got "
              + java.util.Arrays.toString(roundTrip));
    }

    // Nodes are reused in place: old head becomes the tail and new head is old tail
    total[0]++;
    ListNode head = build(new int[] {1, 2, 3});
    ListNode oldTail = head.next.next;
    ListNode newHead = sol.reverseList(head);
    if (newHead == oldTail && head.next == null) {
      passed[0]++;
      System.out.println("PASS  In-place reversal (node identity, old head's next is null)");
    } else {
      System.out.println("FAIL  In-place reversal (node identity, old head's next is null)");
    }

    // Visual demo
    ListNode demo = build(new int[] {1, 2, 3, 4, 5});
    sol.printList(demo);
    sol.printList(sol.reverseList(demo));

    System.out.println("\n" + passed[0] + "/" + total[0] + " tests passed");
  }

  private static void check(
      Solution sol, String name, int[] input, int[] passed, int[] total) {
    total[0]++;
    int[] expected = new int[input.length];
    for (int i = 0; i < input.length; i++) {
      expected[i] = input[input.length - 1 - i];
    }
    int[] actual = toArray(sol.reverseList(build(input)));
    if (java.util.Arrays.equals(expected, actual)) {
      passed[0]++;
      System.out.println("PASS  " + name);
    } else {
      System.out.println(
          "FAIL  "
              + name
              + ": expected "
              + summarize(expected)
              + " got "
              + summarize(actual));
    }
  }

  private static ListNode build(int[] values) {
    ListNode dummy = new ListNode();
    ListNode tail = dummy;
    for (int v : values) {
      tail.next = new ListNode(v);
      tail = tail.next;
    }
    return dummy.next;
  }

  /** Converts a list to an array; stops after 10,000 nodes to guard against accidental cycles. */
  private static int[] toArray(ListNode head) {
    java.util.List<Integer> vals = new java.util.ArrayList<>();
    for (ListNode n = head; n != null && vals.size() <= 10_000; n = n.next) {
      vals.add(n.val);
    }
    return vals.stream().mapToInt(Integer::intValue).toArray();
  }

  private static String summarize(int[] arr) {
    if (arr.length <= 20) {
      return java.util.Arrays.toString(arr);
    }
    return "[" + arr[0] + ", " + arr[1] + ", ... , " + arr[arr.length - 1] + "] (len " + arr.length + ")";
  }

  public void printList(ListNode head) {
    ListNode curr = head;
    System.out.println();
    while (curr != null) {
      System.out.print(curr.val);
      if (curr.next != null) {
        System.out.print("->");
      }
      curr = curr.next;
    }
    System.out.println();
  }

  public ListNode reverseList(ListNode head) {
    if (head == null || head.next == null) {
      return head;
    }
    ListNode prev = null;
    ListNode curr = head;
    while (curr != null) {
      ListNode next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    return prev;
  }

  private static class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    public ListNode(int val) {
      this.val = val;
    }

    public ListNode(int val, ListNode next) {
      this.val = val;
      this.next = next;
    }
  }
}
