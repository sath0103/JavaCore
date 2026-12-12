package Streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HashMapIterationStream {

    static void main(String[] args) {

        Map<Integer,String> mapvalues= new HashMap<>();
        mapvalues.put(1,"satheesh1");
        mapvalues.put(2,"satheesh2");
        mapvalues.put(4,"satheesh4");
        mapvalues.put(10,"satheesh10");
        mapvalues.put(9,"satheesh9");
        mapvalues.put(7,"satheesh7");
       mapvalues.put(7,"satheesh8");

        mapvalues.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(System.out::println);

        //2nd scenario

        List<String> stringList = Arrays.asList("Arun","Kravind","Kumar","Bala");

        final Map<String, Integer> collect = stringList.stream().collect(Collectors.
                toMap(name ->name,
                        //Function.identity()
                        name -> name.length()


                ));

        collect.forEach((k,v)-> System.out.println(k +" "+v));
    }


}
