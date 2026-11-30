package LeetCode729;

import java.util.TreeMap;

/**
 * LeetCode 729: My Calendar I Related / similar problem from today's NeetCode practice. Pattern:
 * Intervals
 *
 * <p>Problem: You are implementing a program to use as your calendar. We can add a new event if
 * adding the event will not cause a double booking.
 *
 * <p>A double booking happens when two events have some non-empty intersection (i.e., some moment
 * is common to both events.).
 *
 * <p>The event can be represented as a pair of integers startTime and endTime that represents a
 * booking on the half-open interval [startTime, endTime), the range of real numbers x such that
 * startTime <= x < endTime.
 *
 * <p>Implement the MyCalendar class:
 *
 * <p>- MyCalendar() Initializes the calendar object.
 *
 * <p>- boolean book(int startTime, int endTime) Returns true if the event can be added to the
 * calendar successfully without causing a double booking. Otherwise, return false and do not add
 * the event to the calendar.
 *
 * <p>Example 1:
 *
 * <p>Input ["MyCalendar", "book", "book", "book"] [[], [10, 20], [15, 25], [20, 30]] Output [null,
 * true, false, true]
 *
 * <p>Explanation MyCalendar myCalendar = new MyCalendar(); myCalendar.book(10, 20); // return True
 * myCalendar.book(15, 25); // return False, It can not be booked because time 15 is already booked
 * by another event. myCalendar.book(20, 30); // return True, The event can be booked, as the first
 * event takes every time less than 20, but not including 20.
 *
 * <p>Constraints:
 *
 * <p>- 0 <= start < end <= 10^9
 *
 * <p>- At most 1000 calls will be made to book.
 *
 * <p>Link: https://leetcode.com/problems/my-calendar-i/
 */
class MyCalendar {
  private TreeMap<Integer, Integer> calendar = null;

  public MyCalendar() {
    calendar = new TreeMap<>();
  }

  public static void main(String[] args) {
    MyCalendar sol = new MyCalendar();
    System.out.println(sol.book(10, 20) ? "PASS" : "FAIL");
    System.out.println(sol.book(20, 30) ? "PASS" : "FAIL");
    System.out.println(sol.book(15, 20) ? "FAIL" : "PASS");
    System.out.println(sol.book(30, 50) ? "PASS" : "FAIL");
  }

  public boolean book(int startTime, int endTime) {
    if (startTime >= endTime) return false;
    calendar.merge(startTime, 1, Integer::sum);
    calendar.merge(endTime, -1, Integer::sum);
    int activeEvents = 0;
    for (int delta : calendar.values()) {
      activeEvents += delta;
      if (activeEvents > 1) {
        rollback(startTime, -1);
        rollback(endTime, 1);
        return false;
      }
    }
    return true;
  }

  private void rollback(int time, int change) {
    int value = calendar.get(time) + change;
    // calendar.merge(time, change, Integer::sum);
    if (value == 0) {
      calendar.remove(time);
    } else {
      calendar.put(time, value);
    }
  }
}

/**
 * Your MyCalendar object will be instantiated and called as such: MyCalendar obj = new
 * MyCalendar(); boolean param_1 = obj.book(startTime,endTime);
 */
