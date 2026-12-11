package Collections;

import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyonWriteArrayList {
    public static void main(String[] args) {

        List<Integer> integerList= new CopyOnWriteArrayList<>();

        integerList.add(10);
        integerList.add(20);
        integerList.add(50);

        ListIterator<Integer> listIterator= integerList.listIterator();
        integerList.add(100);
        while(listIterator.hasNext())
        {
          int number=listIterator.next();
            integerList.add(200);
        }

        System.out.println(integerList.size());

    }
}
