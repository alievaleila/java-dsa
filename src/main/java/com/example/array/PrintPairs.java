package com.example.array;

public class PrintPairs {
    public static void printPairs(int[]arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.println(arr[i]+" ,"+ arr[j]);
            }
        }
    }

    public static void main(String[] args) {
        printPairs(new int[]{2,4,5});
    }
}
