package com.dsa.arrays.tpsw;

/**
 * LeetCode 1358: Number of Substrings Containing All Three Characters
 *
 * Progression (good order to explain in an interview):
 *   1. bruteForce     -> O(n^2), try every starting index
 *   2. slidingWindow  -> O(n),   track the latest position of a, b, and c
 */
public class NoOfSubstringsContainingAll3Chars1358 {

    /**
     * APPROACH 1: Brute force
     *
     * Idea:
     *  - Try every index i as a starting point.
     *  - Count frequencies of a, b, and c in s[i..j].
     *  - At the first j where all three characters are present, every substring
     *    s[i..j], s[i..j+1], ..., s[i..n-1] also contains all three.
     *  - Add n - j to the answer and stop extending from i.
     *
     * Time:  O(n^2)  (n starts, each can scan at most n characters)
     * Space: O(1)
     */
    public static int bruteForce(String s){
        int count = 0;
        for(int i=0; i<s.length(); i++){
            int[] map = new int[3];
            for (int j=i; j<s.length(); j++){
                char ch = s.charAt(j);
                if (ch >= 'a' && ch <= 'c') {
                    map[ch - 'a']++;
                }
                if (map[0] > 0 && map[1] > 0 && map[2] > 0){
                    count += s.length() - j;
                    break;
                }
            }
        }
        return count;
    }

    /**
     * APPROACH 2: Sliding window / last-seen tracking
     *
     * Idea:
     *  - Keep the latest index of a, b, and c seen so far.
     *  - At right end j, the earliest valid start is the smallest of the three
     *    last-seen indices.
     *  - Any start i from 0 through earliestValidStart is valid, so add
     *    earliestValidStart + 1 substrings ending at j.
     *
     * Example: s = "abcabc"
     *  - Once a, b, and c have been seen, each later j adds new valid substrings.
     *
     * Time:  O(n)
     * Space: O(1)
     */
    public static int slidingWindow(String s) {
        int count = 0;
        int[] lastSeen = new int[]{-1, -1, -1};
        for(int j=0; j<s.length(); j++){
            char ch = s.charAt(j);
            if (ch >= 'a' && ch <= 'c') {
                lastSeen[ch-'a'] = j;
            }
            if(lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1){
                count+=(1+Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2])));
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String s = "abcabc";
        System.out.println(bruteForce(s));       // 10
        System.out.println(slidingWindow(s));    // 10
    }
}
