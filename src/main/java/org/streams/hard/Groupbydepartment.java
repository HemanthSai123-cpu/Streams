package org.streams.hard;

import java.util.*;
import java.util.stream.Collectors;

public class Groupbydepartment {
    public static void main(String args[])
    {
        List<Employee>  lj1= new ArrayList<>();
        lj1.add(new Employee("Ravi","CSE"));
        lj1.add(new Employee("Revi","ECE"));
        lj1.add(new Employee("Lodu","CSE"));
        lj1.add(new Employee("Kolu","ECE"));

        Map<String,List<Employee>> kh1=lj1.stream().
                collect(Collectors.groupingBy(e->e.department));
        System.out.println(kh1);
    }
}
class Employee
{
    String name;
    String department;
    Employee(String name,String department)
    {
     this.name=name;
     this.department=department;
    }
    @Override
    public String toString()
    {
        return name;
    }
}