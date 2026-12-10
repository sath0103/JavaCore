package Streams;

import java.util.List;

public class ExtractUniqueDepartment {

    public  static void main(String[] args)
    {

        List<Employee> employeeList= List.of(
                new Employee(1,"Satheesh","MCA",8000),
                new Employee(1,"kumar","BCA",6000),
                new Employee(1,"Suresh","BCA",6000),
                new Employee(1,"Bawa","BCA",4000),
                new Employee(1,"kumaran","MCA",2000),
                new Employee(1,"karthick","BCOM",6000)

    );
       List<String> department= employeeList.stream().map(e->e.department).distinct().toList();
        department.forEach(System.out::println);
}
}
