package org.example.easy;

import java.util.*;
import java.util.stream.Collectors;

public class Countfrequencyofwordinlist {
    public static void main(String args[])
    {
        List<String> lg1= Arrays.asList("Aviny","lokij","lollo","Aviny");
        Map<String,Long> hk1=lg1.stream().
                               collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(hk1);
        LinkedHashMap<String,Long> hk2=lg1.stream().
                collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()));
        System.out.println(hk2);
        //Collectors.groupingby takes 3 parameters i.e classifier,map supppier,downstream
        // classifier
        //map supplier-> defines map(default) or linkedhashmap or Linkedhashmap or TREE
        //Downstream tells how to process grouped elements
    }
}
