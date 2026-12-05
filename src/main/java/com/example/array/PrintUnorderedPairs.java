package com.example.array;

public class PrintUnorderedPairs {
    public static void printUnordered(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.println(arr[i] + " ," + arr[j]);
            }
        }
    }

    public static void printUnorderedPairs(int[] arrA, int[] arrB) {
        for (int i = 0; i < arrA.length; i++) {
            for (int j = 0; j < arrB.length; j++) {
                if (arrA[i] < arrB[j]) {
                    System.out.println(arrA[i] + " ," + arrB[j]);
                }
            }
        }
    }

    public static void print(int[] arrA, int[] arrB) {
        for (int i = 0; i < arrA.length; i++) {                  //O(A)
            for (int j = 0; j < arrB.length; j++) {              //O(B)
                for (int k = 0; k < 100000; k++) {               //O(1)
                    System.out.println(arrA[i] + " ," + arrB[j]);//O(1)
                }
            }
        }
    }

    public static void main(String[] args) {
        printUnordered(new int[]{2, 545, 53});
        printUnorderedPairs(new int[]{22, 23, 56}, new int[]{33, 43, 44});
        print(new int[]{11,2,3,4}, new int[]{44,3,2,1});
    }
}
