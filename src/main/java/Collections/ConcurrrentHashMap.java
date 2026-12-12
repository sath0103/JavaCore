package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ConcurrrentHashMap {
    static void main(String[] args) {


        Map<String, String> keyValue= new ConcurrentHashMap<>(); {

            keyValue.put("Satheesh","coimbatore");
            keyValue.put("kumar","palani");
            keyValue.put("Raj","chennai");
            for(Map.Entry<String,String> entrymap:keyValue.entrySet())
            {
                keyValue.put("kumaran","coimbatore");
               // keyValue.put("kumaran1",null);
                keyValue.remove("kumar");
                keyValue.putIfAbsent("kumar","palani");
                keyValue.remove("Raj");
                keyValue.computeIfAbsent("Raj",(r)->"kumar");
            }
            System.out.println(keyValue.size());

            keyValue.forEach((k1,v1)->System.out.println(k1 +" "+v1));
        }
    }
}
