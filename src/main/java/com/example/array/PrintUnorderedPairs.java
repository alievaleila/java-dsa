package com.example.array;

public class PrintUnorderedPairs {
    public static void printUnordered(int[] arr){
        for(int i=0;i<arr.length;i++){
            for (int j = i+1; j < arr.length; j++) {
                System.out.println(arr[i]+" ,"+arr[j]);
            }
        }
    }

    public static void main(String[] args) {
        printUnordered(new int[]{2,545,53});
    }
}
