package Collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayListunsupportoperationException
{
    public static  void main(String[] arg)
    {
        List<Integer> integerList= Arrays.asList(10,30,40,50);


        Iterator<Integer> itr=integerList.iterator();

        while(itr.hasNext())
        {
            Integer num=itr.next();
            //integerList.add(50);//un supported operation exception because its fixed size

            if(num==10)
            {
                final boolean add = integerList.add(40);
            }
        }



    }
}
