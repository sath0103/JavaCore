import java.util.Arrays;

public class RotateAnArray {

    public static void main(String[] args)

    {
        int[] arr={3,4,5,1,2};
        int k=2;
        int n=arr.length;
        k=k%n; //2

int[]result=new int[arr.length];
for(int i=0;i< arr.length;i++)
{
    result[i]=arr[(i+k)%n];
}
        System.out.println(Arrays.toString(result));
    }
}
