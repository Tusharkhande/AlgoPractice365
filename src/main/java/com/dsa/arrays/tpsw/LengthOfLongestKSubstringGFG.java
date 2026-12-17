package com.dsa.arrays.tpsw;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/**
 * Longest Substring with Exactly K Distinct Characters
 *
 * Progression (good order to explain in an interview):
 *   1. bruteForce     -> O(n^2), try every starting index
 *   2. slidingWindow  -> O(n),   shrink until at most k characters remain,
 *                                then track windows with exactly k characters
 *   3. slidingWindow2 -> O(n),   same window using a frequency map
 */
public class LengthOfLongestKSubstringGFG {

    /**
     * APPROACH 1: Brute force
     *
     * Idea:
     *  - Try every index i as a starting point.
     *  - Add characters from i to j to a set.
     *  - Stop as soon as the set contains more than k characters.
     *  - Update max only for windows that contain exactly k characters.
     *
     * Time:  O(n^2)  (n starts, each can scan up to n characters)
     * Space: O(k)
     */
    public static int bruteForce(String str, int k){
        int max = -1;
        for (int i=0; i<str.length(); i++){
            Set<Character> set = new HashSet<>();
            for(int j=i; j<str.length(); j++){
                set.add(str.charAt(j));
                if(set.size()> k){
                    break;
                }
                if(set.size() == k){
                    max = Math.max(max, j-i+1);
                }
            }
        }
        return max;
    }

    /**
     * APPROACH 2: Sliding window with a while-loop
     *
     * Idea:
     *  - Keep [i, j] as a window with at most k distinct characters.
     *  - Count character frequencies in a HashMap.
     *  - When the window has more than k types, move i forward.
     *  - Remove a character type from the map when its frequency becomes zero.
     *  - Update max only when the window has exactly k distinct characters.
     *
     * Time:  O(n)  (i and j only move forward)
     * Space: O(k)
     */
    public static int slidingWindow(String str, int k){
        int max = -1;
        int i=0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int j=0; j<str.length(); j++){
            char ch = str.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0)+1);
            while (map.size() > k){
                map.put(str.charAt(i), map.get(str.charAt(i))-1);
                if (map.get(str.charAt(i)) == 0){
                    map.remove(str.charAt(i));
                }
                i++;
            }
            if (map.size()==k){
                max = Math.max(max, j-i+1);
            }
        }
        return max;
    }

    /**
     * APPROACH 3: Sliding window with frequency-based shrinking
     *
     * Idea:
     *  - Keep the frequency of every character in the current window.
     *  - Add str[j] at the right end.
     *  - If the window has more than k types, remove characters from the left
     *    until only k types remain.
     *  - Update max with the size of the valid window.
     *
     * Time:  O(n)
     * Space: O(k)
     */
    public static int slidingWindow2(String str, int k){
        int max = -1;
        int i=0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int j=0; j<str.length(); j++){
            char ch = str.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0)+1);
            while (map.size() > k){
                map.put(str.charAt(i), map.get(str.charAt(i))-1);
                if (map.get(str.charAt(i)) == 0){
                    map.remove(str.charAt(i));
                }
                i++;
            }
            if (map.size()==k){
                max = Math.max(max, j-i+1);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        String str = "aabacbebebe";
        int k = 3;
        System.out.println(bruteForce(str, k));      // 7
        System.out.println(slidingWindow(str, k));   // 7
        System.out.println(slidingWindow2(str, k));  // 7
    }
}
