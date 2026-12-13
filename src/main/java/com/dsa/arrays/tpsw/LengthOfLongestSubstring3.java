package com.dsa.arrays.tpsw;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 3: Longest Substring Without Repeating Characters
 *
 * Progression (good order to explain in an interview):
 *   1. bruteForce     -> O(n^2), restarts on every duplicate
 *   2. slidingWindow  -> O(n),   Set + shrink left one step at a time
 *   3. slidingWindow2 -> O(n),   Map of last index + jump left directly
 */
public class LengthOfLongestSubstring3 {

    /**
     * APPROACH 1: Brute force
     *
     * Idea:
     *  - Try every index i as a starting point.
     *  - From i, keep extending j and add characters to a set.
     *  - The moment a character repeats (set.add returns false), stop.
     *    str[i..j-1] was the longest unique substring from this start.
     *  - Take the max over all starts.
     *
     * Problem (the waste):
     *  - On a duplicate we throw the set away and restart from i + 1.
     *  - The characters between i + 1 and j - 1 were already known to be
     *    unique, but we re-check them again. That is repeated work.
     *
     * Time:  O(n^2)  (n starts, each can scan up to n characters)
     * Space: O(min(n, k)), k = size of the character set
     */
    public int bruteForce(String str) {
        int max = 0;
        for (int i = 0; i < str.length(); i++) {
            Set<Character> set = new HashSet<>();   // fresh set for every start
            for (int j = i; j < str.length(); j++) {
                if (!set.add(str.charAt(j))) {      // add() returns false => duplicate
                    break;                          // stop extending from this start
                }
                max = Math.max(max, j - i + 1);     // str[i..j] is unique, update max
            }
        }
        return max;
    }

    /**
     * APPROACH 2: Sliding window with a HashSet
     *
     * Idea:
     *  - Keep a window [i, j] that always contains only unique characters.
     *  - The set holds exactly the characters inside the window.
     *  - j (right) moves forward every step to grow the window.
     *  - If str[j] is already in the set, move i (left) forward, removing
     *    characters from the set, until the duplicate is gone.
     *  - Then add str[j] and update max with the window size.
     *
     * Why it beats brute force:
     *  - No restarts. Both i and j only move forward, never backward.
     *  - Each character is added once and removed at most once.
     *
     * Time:  O(n)  (at most 2n steps in total)
     * Space: O(min(n, k))
     */
    public int slidingWindow(String str) {
        int max = 0;
        Set<Character> set = new HashSet<>();
        int i = 0;                                  // left end of the window
        for (int j = 0; j < str.length(); j++) {    // j = right end of the window
            // Shrink from the left until str[j] is no longer in the window
            while (set.contains(str.charAt(j))) {
                set.remove(str.charAt(i));          // drop the leftmost character
                i++;                                // window start moves forward
            }
            set.add(str.charAt(j));                 // window is valid again, add str[j]
            max = Math.max(max, j - i + 1);         // current window size
        }
        return max;
    }

    /**
     * APPROACH 3: Sliding window with a HashMap (last seen index)
     *
     * Idea:
     *  - Same window [i, j], but instead of a set we store each character's
     *    LAST seen index in a map.
     *  - On a duplicate, jump i directly to (last index of that character + 1)
     *    instead of moving it one step at a time.
     *
     * Important check: map.get(c) >= i
     *  - The map keeps old entries, even for characters that are now OUTSIDE
     *    the window (index < i). Those are not real duplicates.
     *  - Without this check, i could move backward and break the window.
     *  - Example "abba": at the last 'a', the map says index 0, but i is
     *    already 2, so 'a' is not in the window and i must stay at 2.
     *    (Equivalent shortcut: i = Math.max(i, map.get(c) + 1))
     *
     * Time:  O(n)  (single pass)
     * Space: O(min(n, k))
     */
    public int slidingWindow2(String str) {
        int max = 0;
        Map<Character, Integer> map = new HashMap<>();   // char -> last index seen
        int i = 0;                                       // left end of the window
        for (int j = 0; j < str.length(); j++) {
            // Duplicate only if it was seen AND its last index is inside the window
            if (map.containsKey(str.charAt(j)) && map.get(str.charAt(j)) >= i) {
                i = map.get(str.charAt(j)) + 1;          // jump just past the earlier copy
            }
            map.put(str.charAt(j), j);                   // always update the last index
            max = Math.max(max, j - i + 1);              // current window size
        }
        return max;
    }

    public static void main(String[] args) {
        LengthOfLongestSubstring3 sol = new LengthOfLongestSubstring3();
        String s = "pwwkew";
        System.out.println(sol.bruteForce(s));      // 3
        System.out.println(sol.slidingWindow(s));   // 3
        System.out.println(sol.slidingWindow2(s));  // 3
    }
}