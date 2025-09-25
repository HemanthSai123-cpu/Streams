package org.example.easy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Uppercaseandcountfirstletters {
    public static void main(String args[])
    {
        List<String> la1= Arrays.asList("work","jerk","perK","pilmi");
        List<String>  la2=la1.stream()
                .map(n->n.toUpperCase())
                .collect(Collectors.toList());
        System.out.println(la2);
         long count=la1.stream().filter(n->n.startsWith("p"))
                .count();
        System.out.println("count of Strings that start with ltter P is "+count);
    }
}
