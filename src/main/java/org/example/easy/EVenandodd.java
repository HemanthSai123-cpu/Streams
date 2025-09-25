package org.example.easy;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EVenandodd {
    public static void main(String args[])
    {
        List<Integer> lr1= Arrays.asList(1,2,3,4,5);
        Map<Boolean,List<Integer>> ko1=lr1.stream().
                collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(ko1.get(true));
        System.out.println(ko1.get(false));
        System.out.println(ko1);
        //collect() method takes one parameter i.e object of Collectors and partitionby returns
        //object of collectors and partitionby takes object of predicate and predicate is a functional interface
        //and it can be implemented using annonymous inner class

    }
}
