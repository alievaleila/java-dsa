package com.example.array;

public class SumAndProductOfArray {
    public static void spof(int[]arr){
        int sum=0;
        int product=1;

        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
            product*=arr[i];
        }

        System.out.println(sum+" ,"+product);
    }

    public static void main(String[] args) {
        spof(new int[]{2,3,4});
    }
}
