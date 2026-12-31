package arrays.twoDimentionArray;

import java.util.Arrays;

public class TwoDimentionArray {

    public static void main(String[] args) {

        int[][] arr = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("2D Array :");
        System.out.println("original array base address : " + arr);

        int count = 1;
        for (int[] is : arr) {
            System.out.println("Row " + count++ + " Address : " + is);
        }


        int[][] arr2 = new int[3][4]; // [row][column]

        System.out.println("\nArray 2 : ");

        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }

    }

}
