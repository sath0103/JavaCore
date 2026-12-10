import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {
        int[] arr = {30,20,50,10,70,80,15,80};
        int i, j;
        //first sort the array
        for (i = 0; i < arr.length - 1; i++) {
            for (j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));

        int target=10;

    }
}
