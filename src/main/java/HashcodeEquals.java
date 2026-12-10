import java.util.HashMap;
import java.util.Map;

public class HashcodeEquals {

    public  static  void main(String[] args)
    {
        Employee e1=new Employee(1,"satheesh",500);
        Employee e2=new Employee(1,"satheesh",500);

        System.out.println(e1==e2);//false
        System.out.println(e1.equals(e2));//true

        Map<Employee,String> map=new HashMap<>();
        map.put(e1,"javadeveloper");
        e1.setSalary(2000);

        System.out.println(map.get(e1));
        System.out.println(e1.getClass());
        System.out.println(e1 instanceof Employee);

    }
}
