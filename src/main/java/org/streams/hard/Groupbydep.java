package org.streams.hard;

import java.util.*;
import java.util.stream.Collectors;

public class Groupbydep {
    public static void main(String args[])
    {
        List<Employee1>  lj1= new ArrayList<>();
        lj1.add(new Employee1("Ravi","CSE","cricket"));
        lj1.add(new Employee1("Revi","ECE","cricket"));
        lj1.add(new Employee1("Lodu","CSE","chess"));
        lj1.add(new Employee1("Kolu","ECE","hockey"));

        Map<String,List<Employee1>> kh1=lj1.stream().
                collect(Collectors.groupingBy(e->e.department));
        System.out.println(kh1);
    }
}
class Employee1
{
    String name;
    String department;
    String hobby;
    Employee1(String name,String department,String hobby)
    {
        this.name=name;
        this.department=department;
        this.hobby=hobby;
    }
    @Override
    public String toString()
    {
        return name+" "+ hobby;

    }
}