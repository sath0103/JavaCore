package Streams;

import java.util.List;

public class Extractonlyemployeenames {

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
        List<String> namelist=employeeList.stream().map(emp->emp.getName()).toList();
        for(String name:namelist)
        {
            System.out.println(name);
        }
    }
}
