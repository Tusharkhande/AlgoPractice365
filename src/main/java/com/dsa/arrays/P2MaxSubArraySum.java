package com.dsa.arrays;

public class P2MaxSubArraySum {

    public static int bruteForce(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                int currSum = 0;
                for (int k = i; k<=j; k++){
                    currSum += arr[k];
                }
                max = Math.max(currSum, max);
            }
        }
        return max;
    }

    public static int prefixSum(int arr[]){
        int max = Integer.MIN_VALUE;
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for (int i=1; i<arr.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        for (int i=0; i<arr.length; i++){
            for (int j=i; j<arr.length; j++){
                int currSum = i==0 ? prefix[j] : prefix[j] - prefix[i-1];
                max = Math.max(max, currSum);
            }
        }
        return max;
    }

    public static int kadanes(int arr[]){
        int max = Integer.MIN_VALUE;
        int curr = 0;
        for(int i=0; i<arr.length; i++){
            curr+=arr[i];
            if (curr < 0){
                curr = 0;
            }
            max = Math.max(curr, max);
        }
        return max;
    }

    public static void main(String[] args) {

    }
}
