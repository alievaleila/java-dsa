package com.example.array.singledimension;

public class SingleDimensionArray {

    int[] arr = null;

    //Constructor
    public SingleDimensionArray(int sizeOfArray) {
        arr = new int[sizeOfArray];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.MIN_VALUE;
        }
    }

    //Insert a value into the array
    public void insertArray(int location, int valueToBeInserted) {
        try {
            if (arr[location] == Integer.MIN_VALUE) {
                arr[location] = valueToBeInserted;
            } else {
                System.out.println("This index is already occupied");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index to access array");
        }
    }

    //Array Traversal
    public void traverseArray() {
        try {
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
        } catch (Exception e) {
            System.out.println("Array no longer exists");
        }
    }

    //Search for an element in the array
    public void searchInArray(int valueToBeSearched) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == valueToBeSearched) {
                System.out.println("Value is found at the index of" + i);
                return;
            }
        }
        System.out.println("Value is not found");
    }

    //Deleting an element from the array
    public void deleteValue(int valueToDeleteIndex) {
        try {
            arr[valueToDeleteIndex] = Integer.MIN_VALUE;
            System.out.println("Deleted value at index of" + valueToDeleteIndex);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index to access array");
        }
    }
}
