package com.example.array.singledimension;

public class TwoDimensionalArray {

    int[][] arr = null;

    //Constructor
    public TwoDimensionalArray(int numberOfRows, int numberOfColumns) {
        this.arr = new int[numberOfRows][numberOfColumns];
        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[0].length; column++) {
                arr[row][column] = Integer.MIN_VALUE;
            }
        }
    }

    //Insert a value into the array
    public void insertValueInTheArray(int row, int column, int value) {
        try {
            if (arr[row][column] == Integer.MIN_VALUE) {
                arr[row][column] = value;
                System.out.println("The value is inserted successfully");
            } else {
                System.out.println("This cell is already occupied");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index for 2D array");
        }
    }

    //Accessing cell value from given array
    public void accessCell(int row, int col) {
        System.out.println("\nAccessing Row#" + row + ", Col#" + col);
        try {
            System.out.println("Cell value is " + arr[row][col]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index for 2D array");
        }
    }

    //Traverse 2D array
    public void traverse2DArray() {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[0].length; col++) {
                System.out.println(arr[row][col] + " ");
            }
            System.out.println();
        }
    }

    //Searching for a single value from the array
    public void searchingValue(int value) {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[0].length; col++) {
                if (arr[row][col] == value) {
                    System.out.println("The value is founded at row: " + row + " , Column: " + col);
                    return;
                }
            }
        }
        System.out.println("Value is not found");
    }

    //Deleting a value from an array
    public void deleteValueFromArray(int row, int col) {
        try {
            arr[row][col] = Integer.MIN_VALUE;
            System.out.println("Value is deleted successfully");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("This index is not valid for 2D array");
        }
    }
}
