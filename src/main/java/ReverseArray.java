public class ReverseArray {

    public static void main(String[] args)
    {

        int[] arr = {10, 20, 30, 40, 5};

        int left=0;
        int right= arr.length-1;

        while(left<right)
        {
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;

        }
        System.out.println(arr[0]+ ""+arr[1]+""+arr[2]);
    }
}
