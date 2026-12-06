package arrays.easy.twoDimentionArray;

public class Print2DArray {

    public static void main(String[] args) {


        int[][] arr = {
            {10, 20, 30, 40},
            {50,  60, 70, 80},
            {90, 100, 110, 120},
            {130, 140, 150, 160}
        };

        System.out.println("Original Matrix : ");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nColumn Wise Matrix : ");

        for (int i = 0; i < arr.length; i++) {
             for(int j = 0; j < arr.length; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }


        System.out.println("\nZig-Zack Matrix : ");
        
        for (int i = 0; i < arr.length; i++) {
            if(i%2 == 0){
                for(int j = 0; j < arr.length; j++) {
                    System.out.print(arr[i][j] + " ");
                }
            } else {
                for(int j = arr.length - 1; j >=  0; j--) {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }

    }

}
