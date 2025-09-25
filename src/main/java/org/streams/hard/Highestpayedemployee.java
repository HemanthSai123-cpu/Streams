package org.streams.hard;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Highestpayedemployee {
    public static void main(String args[]) {
        List<Employee3> employees = Arrays.asList(
                new Employee3("Alice", 60000),
                new Employee3( "Bob", 75000),
                new Employee3("Charlie", 50000),
                new Employee3( "David", 80000),
                new Employee3( "Eve", 90000)
        );
        List<Employee3> m1 = employees.stream().sorted(Comparator.comparingInt((Employee3 e)->e.salary).reversed())
                .collect(Collectors.toList());
        System.out.println(m1);
    }
}

class Employee3
{
    String name;
    Integer salary;
    Employee3(String name,Integer salary)
    {
        this.name=name;
        this.salary=salary;
    }
    public String toString()
    {
        return name+"-"+salary;
    }

}