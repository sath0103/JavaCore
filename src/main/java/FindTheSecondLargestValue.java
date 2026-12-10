public class FindTheSecondLargestValue {
    public static void main(String[] args) {
        int[] arr = {10, 20, 40, 30,5};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {

                secondLargest = largest;
                largest = num;

            } else if (num > secondLargest && num != largest) {

                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Second largest not found");
        } else {
            System.out.println(secondLargest);
        }
    }
}