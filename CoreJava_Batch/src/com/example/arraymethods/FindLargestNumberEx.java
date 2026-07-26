package com.example.arraymethods;

public class FindLargestNumberEx {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 3, 8, 2};
        int largest = findLargest(numbers);
        System.out.println("The largest number is: " + largest);
    }

    private static int findLargest(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }

        int largest = numbers[0]; //5
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        return largest;
    }
}
