package Collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    static void main(String[] args) {

        List<Integer> linketlist= new LinkedList<>();
        linketlist.add(30);
        linketlist.add(40);
        linketlist.add(10);
        linketlist.addFirst(0);
        linketlist.addLast(100);
        for (Integer g:linketlist)
        {
            System.out.println((int)g);
        }

    }
}
