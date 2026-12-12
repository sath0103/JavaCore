package Collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    static void main(String[] args) {

        Map<String,Integer> maptest= new HashMap<>();
maptest.put("satheesh",10);
maptest.put("Kumar",12);
maptest.put("kumaran",30);

for(Map.Entry<String,Integer> iterate: maptest.entrySet())
{
    String name=iterate.getKey();
    int id= iterate.getValue();
    System.out.println(maptest.get(name));

}
    }
}
