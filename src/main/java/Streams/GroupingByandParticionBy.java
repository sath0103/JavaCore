package Streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByandParticionBy {

    public static  void main(String[] args)
    {
        List<Employee> employeeList= List.of(
                new Employee(1,"Satheesh","MCA",8000),
                new Employee(1,"kumar","BCA",6000),
                new Employee(1,"Suresh","BCA",6000),
                new Employee(1,"Bawa","BCA",4000),
                new Employee(1,"kumaran","MCA",2000),
                new Employee(1,"karthick","BCOM",6000)

        );

        final Map<String, List<Employee>> collect = employeeList.stream().collect(Collectors.groupingBy(employee -> employee.department));

        final Map<String, List<String>> collect1 = employeeList.stream().collect(Collectors.groupingBy(employee -> employee.department, Collectors.mapping(Employee::getName, Collectors.toList())));

        collect.forEach((k,v)-> {
            System.out.println(k);
            v.forEach(e->e.getName());

        });

       for( Map.Entry <String, List<Employee>> maplist:collect.entrySet())
        {
            System.out.println(maplist.getKey());
            System.out.println(maplist.getValue());
        }

        for( Map.Entry <String, List<String>> maplist1:collect1.entrySet())
        {
            System.out.println(maplist1.getKey());
            System.out.println(maplist1.getValue());
        }

        // partitionBy


    }
}
