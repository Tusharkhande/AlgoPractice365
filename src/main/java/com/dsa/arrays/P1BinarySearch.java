package com.dsa.arrays;

public class P1BinarySearch {
    public static void main(String[] args) {
        int arr[] = new int[] {};
        System.out.println(binarySearch(arr, 4));
    }

    public static int binarySearch(int[] arr, int key){
        int low =0;
        int high = arr.length-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if (arr[mid] == key){
                return mid;
            }else if (arr[mid] < key){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return -1;
    }
}
