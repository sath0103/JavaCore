package Streams;

import java.util.List;
import java.util.stream.Collectors;

public class CountTotalEmployees {
    public static void main(String[] args)
    {
        List<Employee> employeeList= List.of(
                new Employee(1,"Satheesh","MCA",8000),
                new Employee(1,"kumar","BCA",6000),
                new Employee(1,"Suresh","BCA",6000),
                new Employee(1,"Bawa","BCA",4000),
                new Employee(1,"kumaran","MCA",2000),
                new Employee(1,"karthick","BCOM",6000)

        );

        final long count = employeeList.stream().count();
        System.out.println(count);
        final Long collect = employeeList.stream().map(Employee::getName).collect(Collectors.counting());
        System.out.println(collect);


    }

}
