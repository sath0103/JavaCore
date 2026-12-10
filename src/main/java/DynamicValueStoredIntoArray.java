import com.sun.source.tree.SynchronizedTree;

import java.util.Scanner;

public class DynamicValueStoredIntoArray {

    public static void main(String arg[])
    {


        Scanner input= new Scanner(System.in);
        String sizeInput=input.nextLine().trim();
        int size=Integer.parseInt(sizeInput);

        int[] arr = new int[size];

        for(int i=0;i<size;i++)
        {
            System.out.println("enter your" +i+"position of array");
            String in=input.nextLine();
            System.out.println("stored into array");
            int value=Integer.parseInt(in);
            arr[i]=value;
            }

        for(int j=0;j<arr.length;j++)
        {
            System.out.println(arr[j]);

        }


    }
}
