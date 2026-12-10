package Streams;

import java.util.List;

public class ConvertAllEmployeeNamesUppercase {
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

        final List<String> uppercaseNames = employeeList.stream().map(e -> e.getName().toUpperCase()).toList();

        for(String names: uppercaseNames){
            System.out.println(names);
        }

        final List<Employee> uppercasNames2 = employeeList.stream().map(e -> {
            return new Employee( e.id,e.getName().toUpperCase(),e.getDepartment(),e.getSalary());
        }).toList();
        uppercasNames2.forEach(e-> System.out.println("names"+e.getName()));




        }



    }

