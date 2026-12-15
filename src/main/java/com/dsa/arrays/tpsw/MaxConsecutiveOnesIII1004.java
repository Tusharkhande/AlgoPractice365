package com.dsa.arrays.tpsw;

/**
 * LeetCode 1004: Max Consecutive Ones III
 *
 * Progression (good order to explain in an interview):
 *   1. bruteForce     -> O(n^2), try every starting index
 *   2. slidingWindow  -> O(n),   shrink the window until at most k zeros remain
 *   3. slidingWindow2 -> O(n),   advance the left side once for each right step
 */
public class MaxConsecutiveOnesIII1004 {

    /**
     * APPROACH 1: Brute force
     *
     * Idea:
     *  - Try every index i as a starting point.
     *  - Extend j while counting zeros in arr[i..j].
     *  - Update max whenever the window has at most k zeros.
     *  - Stop extending once the window exceeds k zeros.
     *
     * Time:  O(n^2)  (n starts, each can scan up to n elements)
     * Space: O(1)
     */
    public static int bruteForce(int[] arr, int k) {
        int max = 0;
        for(int i=0; i<arr.length; i++){
            int zeros = 0;
            for(int j=i; j<arr.length; j++){
                if (arr[j] ==0){
                    zeros++;
                }
                if (zeros<=k){
                    max = Math.max(max, j-i+1);
                }else{
                    break;
                }
            }
        }
        return max;
    }

    /**
     * APPROACH 2: Sliding window with a while-loop
     *
     * Idea:
     *  - Keep [i, j] as the longest valid window ending at j.
     *  - Add arr[j] and count the zero if it is one.
     *  - While there are more than k zeros, move i forward.
     *  - Remove a zero from the count when it leaves the window.
     *  - The window now contains at most k zeros, so update max.
     *
     * Time:  O(n)  (i and j only move forward)
     * Space: O(1)
     */
    public static int slidingWindow(int[] arr, int k){
        int max = 0;
        int i = 0;
        int zeros = 0;
        for(int j=0; j<arr.length; j++){
            if (arr[j] == 0){
                zeros++;
            }
            while(zeros>k){
                if (arr[i] == 0){
                    zeros--;
                }
                i++;
            }
            max = Math.max(max, j - i + 1);
        }
        return max;
    }

    /**
     * APPROACH 3: Sliding window with one left-side move
     *
     * Idea:
     *  - The window should contain at most k zeros.
     *  - After adding arr[j], if it exceeds k, move i forward once.
     *  - If arr[i] was zero, decrement the zero count before moving i.
     *
     * This works because the window can only become invalid by one extra zero
     * for each right-side step. Moving i once removes that extra zero.
     *
     * Time:  O(n)
     * Space: O(1)
     */
    public static int slidingWindow2(int[] arr, int k){
        int max = 0;
        int i = 0;
        int zeros = 0;
        for(int j=0; j<arr.length; j++){
            if (arr[j] == 0){
                zeros++;
            }
            if(zeros>k){
                if (arr[i] == 0){
                    zeros--;
                }
                i++;
            }
            max = Math.max(max, j-i+1);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k = 2;
        System.out.println(bruteForce(arr, k));      // 6
        System.out.println(slidingWindow(arr, k));   // 6
        System.out.println(slidingWindow2(arr, k));  // 6
    }
}
