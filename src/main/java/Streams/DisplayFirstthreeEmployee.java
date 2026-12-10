package Streams;

import java.util.Comparator;
import java.util.List;

public class DisplayFirstthreeEmployee {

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

        final List<Employee> first3 = employeeList.stream().sorted(Comparator.comparingInt(Employee::getId)).limit(3).toList();

        first3.forEach(three-> System.out.println(three.getName()));

        //skip first 3 employees
      List<Employee> skipfirst3 = employeeList.stream().sorted(Comparator.comparingInt(Employee::getId)).skip(3).toList();
        skipfirst3.forEach(skipthree-> System.out.println(skipthree.getName()));
    }
}
