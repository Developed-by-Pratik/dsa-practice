public class LinearSearch {
    public static void main(String[] args) {

        int[] arr = {19, 2, 13, 20, 11, 23, 31};
        int target = 11;

        int result = LinearSearch.search(arr, target);

        if (result != -1) {
            System.out.println("Found " + arr[result] +" !!");
        } else {
            System.out.println("Not Found !");
        }
    }

    static int search(int[] arr, int target) {
        for (int i=0; i<arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

}
