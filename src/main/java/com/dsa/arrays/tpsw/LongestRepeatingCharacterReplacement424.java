package com.dsa.arrays.tpsw;

/**
 * LeetCode 424: Longest Repeating Character Replacement
 *
 * Progression (good order to explain in an interview):
 *   1. bruteForce     -> O(n^2), try every starting index
 *   2. slidingWindow  -> O(n),   keep at most k characters that need replacement
 */
public class LongestRepeatingCharacterReplacement424 {

    /**
     * APPROACH 1: Brute force
     *
     * Idea:
     *  - Try every index i as a starting point.
     *  - Count character frequencies from i to j.
     *  - maxf is the count of the most frequent character in the window.
     *  - The number of characters that need replacement is
     *    (window length) - maxf.
     *  - Update max while that number is at most k.
     *
     * Time:  O(n^2)  (n starts, each can scan at most n characters)
     * Space: O(26) = O(1)
     */
    public static int bruteForce(String s, int k){
        int max = 0;
        for(int i=0; i<s.length(); i++){
            int[] map = new int[26];
            int maxf = 0;
            for (int j=i; j<s.length(); j++){
                map[s.charAt(j) - 'A']++;
                maxf = Math.max(maxf, map[s.charAt(j) - 'A']);
                int changes = (j-i+1) - maxf;
                if (changes <=k){
                    max = Math.max(max, j-i+1);
                }else{
                    break;
                }
            }
        }
        return max;
    }

    /**
     * APPROACH 2: Sliding window
     *
     * Idea:
     *  - Keep [i, j] as the current window.
     *  - maxf is the highest frequency of any character in the window.
     *  - If (window length) - maxf > k, there are too many replacements.
     *  - Move i forward and remove the left character until the window is valid.
     *  - Recalculate maxf after i moves.
     *
     * The window size is the answer because replacing all non-majority characters
     * with the majority character would make the whole window equal.
     *
     * Time:  O(n)  (up to 26 frequency checks for each left shrink)
     * Space: O(26) = O(1)
     */
    public static int slidingWindow(String s, int k){
        int max = 0;
        int maxf = 0;
        int map[] = new int[26];
        int i=0;
        for (int j=0; j<s.length(); j++){
            map[s.charAt(j) - 'A']++;
            maxf= Math.max(maxf, map[s.charAt(j) - 'A']);
            while((j-i+1) - maxf > k){
                map[s.charAt(i) - 'A']--;
                maxf = 0;
                for(int key: map){
                    maxf = Math.max(maxf, key);
                }
                i++;
            }
            if ((j-i+1) - maxf <= k){
                max = Math.max(max, j-i+1);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        System.out.println(bruteForce(s, k));    // 4
        System.out.println(slidingWindow(s, k)); // 4
    }
}
