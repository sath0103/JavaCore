package Streams;

import java.util.List;
import java.util.Optional;

public class FindandMatch {

    static void main(String[] args) {

        List<Employee> employeeList= List.of(
                new Employee(1,"Satheesh","MCA",8000),
                new Employee(1,"kumar","BCA",6000),
                new Employee(1,"Suresh","BCA",6000),
                new Employee(1,"Bawa","BCA",4000),
                new Employee(1,"kumaran","MCA",2000),
                new Employee(1,"karthick","BCOM",6000)

        );

        //findfirst
        final Optional<Employee> first = employeeList.stream().filter(e -> e.getSalary() > 6000).findFirst();
        if(first.isPresent())
        {
            System.out.println(first.get().getName());
        }
        //findAny

        final Optional<Employee> findany = employeeList.stream().filter(e -> e.getSalary() > 6000).findAny();
        if(findany.isPresent())
        {
            System.out.println(findany.get().getName());
        }
//anymatch
       boolean anymatch= employeeList.stream().anyMatch(e->e.getSalary()>5000);
        System.out.println(anymatch);
//allmatch
        boolean allmatch= employeeList.stream().anyMatch(e->e.getSalary()>5000);
        System.out.println(allmatch);

        //nonematch
        boolean noneMatch= employeeList.stream().noneMatch(e->e.getSalary()<0);
        System.out.println(noneMatch);
    }
}
