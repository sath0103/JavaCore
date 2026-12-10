import java.util.Scanner;

public class FindLargestNumber {
public static  void main(String args[])

{
    //int[] arr = {10, 25, 5, 40, 15};
    int[] arr = {10, 25, 5, 40, 15};
    int max=0;
    for(int temp:arr)
    {
        if(max<temp)
        {
            max=temp;
        }
    }
    System.out.println(max);


}


}
