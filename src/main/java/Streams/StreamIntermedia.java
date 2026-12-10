package Streams;

import java.util.List;
import java.util.stream.Collectors;

public class StreamIntermedia {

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

        //find employee earning salary more than 5000

        final List<Employee> collect = employeeList.stream().filter(sal -> sal.getSalary() > 5000).toList();
        collect.forEach(e->
        {
            System.out.println(e.getId() +" "+e.getSalary());
        });

        //include bonus
        List<Double> highBonuses=  employeeList.stream().map(StreamIntermedia::calculateAnnualBonus).filter(e->e>5000).toList();
        System.out.println("highBonuses"+highBonuses);

        List<Employee> employeeList1 = employeeList.stream().filter(e -> calculateAnnualBonus(e) > 5000).toList();
        employeeList1.forEach(e-> System.out.println(e.getName()));
    }

    public static Double calculateAnnualBonus(Employee employee) {
        return employee.getSalary()*10;
    }


}




