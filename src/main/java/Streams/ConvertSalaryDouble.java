package Streams;

import java.util.List;

public class ConvertSalaryDouble {

    public static  void main(String[] arg)
    {

        List<Employee> employeeList= List.of(
                new Employee(1,"Satheesh","MCA",8000),
                new Employee(1,"kumar","BCA",6000),
                new Employee(1,"Suresh","BCA",6000),
                new Employee(1,"Bawa","BCA",4000),
                new Employee(1,"kumaran","MCA",2000),
                new Employee(1,"karthick","BCOM",6000)

        );

        final Double collect = employeeList.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println(collect);
    }
}
