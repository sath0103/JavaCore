package Collections;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class HasSetExamples {
    static void main(String[] args) {
        Set<Integer> intvalue= new HashSet<>();

        intvalue.add(10);
        intvalue.add(110);
        intvalue.add(120);
        intvalue.add(310);

        System.out.println(intvalue.size());

      Set<Integer> threadexamps= Collections.synchronizedSet(intvalue)  ;
      Set<Integer> anotherway= ConcurrentHashMap.newKeySet();


    }
}
