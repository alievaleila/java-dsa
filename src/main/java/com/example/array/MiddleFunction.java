package com.example.array;
import java.util.Arrays;
public class MiddleFunction {
    public static int[] middleArray(int[] arr) {

        if (arr.length <= 2) {
            return new int[0];
        }

        int[] middleArray = new int[arr.length - 2];

        int index = 1;

        while (index < arr.length - 1) {
            middleArray[index - 1] = arr[index];
            index++;
        }

        return middleArray;
    }

    public static void main(String[] args) {
        int[]result=middleArray(new int[]{22,12,2,5});
        System.out.println(Arrays.toString(result));
    }
}
