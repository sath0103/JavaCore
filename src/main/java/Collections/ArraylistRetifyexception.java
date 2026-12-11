package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class ArraylistRetifyexception {

    public static  void main(String[] args)
    {
        List<Integer> list= new CopyOnWriteArrayList<>();

        list.add(10);
        list.add(20);
        ListIterator<Integer> itr= list.listIterator();

        while(itr.hasNext())
        {
            int num=itr.next();
            //list.add(40); // concurentModification exception
            if(num==10)
            {
                list.add(40); //again concurrent modification exception occur and using listIteratior also same exception
                //after that using CopyonWriteArrayList will solve this problem
            }

        }

        System.out.println(list.size());

// program 2

        List<Integer> listofInteger= new ArrayList<>();
        listofInteger.add(30);
        listofInteger.add(50);

        ListIterator<Integer> listitr=listofInteger.listIterator();
        while (listitr.hasNext())
        {
            int num1=listitr.next();
            if(num1==30)
            {
                listitr.add(70);
                //System.out.println(listofInteger.get(0));
            }
        }
        System.out.println(listofInteger.size());

    }
}
