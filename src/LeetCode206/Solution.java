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
    ListNode head = new ListNode(1);
    ListNode curr = head;
    ListNode next = new ListNode(2);
    curr.next = next;
    curr = next;
    next = new ListNode(3);
    curr.next = next;
    curr = next;
    next = new ListNode(4);
    curr.next = next;
    curr = next;
    next = new ListNode(5);
    curr.next = next;
    curr = next;
    sol.printList(head);
    ListNode newHead = sol.reverseList(head);
    sol.printList(newHead);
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
