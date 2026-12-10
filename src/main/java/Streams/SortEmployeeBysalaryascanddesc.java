package Streams;

import java.util.Comparator;
import java.util.List;

public class SortEmployeeBysalaryascanddesc {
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
        final List<Employee> desc = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Comparator.comparing(Employee::getName)).reversed()).toList();
        final List<Employee> asc = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Comparator.comparing(Employee::getName))).toList();

        asc.forEach(e-> System.out.println(e.getSalary()));
        desc.forEach(e-> System.out.println(e.getSalary()));


    }
}
