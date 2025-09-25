package org.streams.hard;

import java.util.*;
import java.util.stream.Collectors;


public class Highestsalindep {
    public static void main(String args[])
    {
       List<Employee2> tr1= Arrays.asList(new Employee2("Ajay","IT","cricket",80000),

               new Employee2("Siva","CSE","cricket",90000),
               new Employee2("Ravi","IT","Kabaddi",87000),
               new Employee2("Manasi","CSE","Ice hockey",92000));
        Map<String,Optional<Employee2>> yt1=tr1.stream().collect(Collectors.groupingBy(
                e->e.department,Collectors.maxBy(Comparator.comparingInt(i->i.salary))));
        System.out.println(yt1);

    }

}
class Employee2
{
    String name;
    String department;
    String hobby;
    Integer salary;
    Employee2(String name,String department,String hobby,Integer salary)
    {
        this.name=name;
        this.department=department;
        this.hobby=hobby;
        this.salary=salary;
    }
    @Override
    public String toString()
    {
        return name+"->"+ hobby+"->" + salary;

    }
}
