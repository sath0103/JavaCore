package Streams;

import java.util.Arrays;
import java.util.List;

public class SumExamples {

    public static  void main(String[] arg)
    {
        List<Integer> integerList= Arrays.asList(1,2,3,4,5);

        final int sum = integerList.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);
        final int reduce = integerList.stream().map(Integer::intValue).reduce(0, (a, b) -> a + b);
        System.out.println(reduce);




    }
}
