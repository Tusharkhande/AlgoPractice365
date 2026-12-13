package com.dsa.arrays.tpsw;

/**
 * LeetCode 1423: Maximum Points You Can Obtain from Cards
 *
 * Problem:
 *  - You can take exactly k cards, each time from either the left end or
 *    the right end of the array. Maximize the total points.
 *
 * Key observation:
 *  - If you take i cards from the left, you must take (k - i) from the right.
 *  - So every answer is a split: i left cards + (k - i) right cards,
 *    for i = 0..k. There are only k + 1 possible splits.
 *
 * Progression (good order to explain in an interview):
 *   1. Recursion    -> O(2^k), pick left or right at each step (times out)
 *   2. Brute force  -> O(k^2), try every split, recompute both sums each time
 *   3. This code    -> O(k),   try every split, but update the sums in O(1)
 *
 * Brute force idea (for comparison):
 *  - For each i in 0..k: sum the first i cards + the last (k - i) cards
 *    from scratch. Each split costs up to O(k), so total O(k^2).
 *
 * Why this version is better:
 *  - Moving from split i to split i-1 only changes one card on each side:
 *    remove one card from the left sum, add one card to the right sum.
 *  - That makes each split O(1) instead of O(k).
 */
public class P3MaxPointsCards1423 {

    /**
     * APPROACH: Start with all k cards on the left, then shift one card
     * at a time from the left side to the right side.
     *
     * Steps:
     *  1. leftSum = sum of the first k cards (this is the split: k left, 0 right).
     *  2. Move one card at a time: drop the last card of the left part,
     *     add the next card from the end of the array to the right part.
     *  3. After every shift, update the max of leftSum + rightSum.
     *
     * Example: cardPoints = [1,2,3,4,5,6,1], k = 3
     *   k left, 0 right : [1,2,3]  + []       = 6
     *   2 left, 1 right : [1,2]    + [1]      = 4
     *   1 left, 2 right : [1]      + [6,1]    = 8
     *   0 left, 3 right : []       + [5,6,1]  = 12  <- answer
     *
     * Time:  O(k)  (k to build leftSum + k shifts = 2k, constants are dropped)
     * Space: O(1)
     */
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0;
        int rightSum = 0;

        // Start with the split: all k cards from the left, none from the right
        for (int i = 0; i < k; i++) {
            leftSum += cardPoints[i];
        }
        int maxSum = leftSum;               // best answer so far (k left, 0 right)
        int ri = cardPoints.length - 1;     // next card to take from the right end
        // Shift one card at a time from the left side to the right side
        for (int i = k - 1; i >= 0; i--) {
            leftSum -= cardPoints[i];
            rightSum += cardPoints[ri];
            ri--;
            maxSum = Math.max(maxSum, leftSum + rightSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        P3MaxPointsCards1423 sol = new P3MaxPointsCards1423();
        int[] cards = {1, 2, 3, 4, 5, 6, 1};
        System.out.println(sol.maxScore(cards, 3));  // 12
    }
}