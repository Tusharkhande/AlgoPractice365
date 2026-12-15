package com.dsa.arrays.tpsw;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 904: Fruit Into Baskets
 *
 * Progression (good order to explain in an interview):
 *   1. bruteForce     -> O(n^2), try every starting index
 *   2. slidingWindow  -> O(n),   shrink the window until two fruit types remain
 *   3. slidingWindow2 -> O(n),   remove one left element after a third type appears
 */
public class FruitIntoBaskets904 {

    /**
     * APPROACH 1: Brute force
     *
     * Idea:
     *  - Try every index i as a starting point.
     *  - Add fruits from i to j to a set.
     *  - Update max while the set contains at most two fruit types.
     *  - Stop extending once the window contains a third type.
     *
     * Time:  O(n^2)  (n starts, each can scan up to n elements)
     * Space: O(1)     (at most three fruit types in the set before stopping)
     */
    public int bruteForce(int[] arr) {
        int max = 0;
        for(int i=0; i<arr.length; i++){
            Set<Integer> set = new HashSet<>();
            for(int j=i; j<arr.length; j++){
                set.add(arr[j]);
                if (set.size() <= 2){
                    max = Math.max(max, j-i+1);
                }else{
                    break;
                }
            }
        }
        return max;
    }

    /**
     * APPROACH 2: Sliding window with a frequency map
     *
     * Idea:
     *  - Keep [i, j] as a window containing at most two fruit types.
     *  - Count the frequency of each fruit type in the map.
     *  - j extends the window and i shrinks it when a third type appears.
     *  - Remove a fruit type from the map when its frequency becomes zero.
     *
     * Time:  O(n)  (i and j only move forward)
     * Space: O(k)  (at most k fruit types tracked, k <= 3 for this problem)
     */
    public static int slidingWindow(int arr[]){
        int max = 0;
        int i=0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int j = 0; j< arr.length; j++){
            map.put(arr[j], map.getOrDefault(arr[j], 0)+1);
            if (map.size()>2){
                while(map.size()>2){
                    map.put(arr[i], map.get(arr[i]) -1);
                    if (map.get(arr[i]) == 0){
                        map.remove(arr[i]);
                    }
                    i++;
                }
            }
            if (map.size() <= 2){
                max = Math.max(max, j-i+1);
            }
        }
        return max;
    }

    /**
     * APPROACH 3: Sliding window with one left-side move
     *
     * Idea:
     *  - The window can contain at most two fruit types.
     *  - After arr[j] introduces a third type, move i forward once.
     *  - Decrement that left fruit's count, removing it from the map at zero.
     *
     * This works because the window becomes invalid by only one new fruit type
     * at each right-side step.
     *
     * Time:  O(n)
     * Space: O(k)
     */
    public static int slidingWindow2(int arr[]){
        int max = 0;
        int i=0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int j = 0; j< arr.length; j++){
            map.put(arr[j], map.getOrDefault(arr[j], 0)+1);
            if (map.size()>2){
                if(map.size()>2){
                    map.put(arr[i], map.get(arr[i]) -1);
                    if (map.get(arr[i]) == 0){
                        map.remove(arr[i]);
                    }
                    i++;
                }
            }
            if (map.size() <= 2){
                max = Math.max(max, j-i+1);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        FruitIntoBaskets904 sol = new FruitIntoBaskets904();
        int[] fruits = {1, 2, 1, 2, 3, 1, 2};
        System.out.println(sol.bruteForce(fruits));       // 4
        System.out.println(slidingWindow(fruits));        // 4
        System.out.println(slidingWindow2(fruits));       // 4
    }
}
