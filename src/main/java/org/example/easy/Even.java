package org.example.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Even {
    public static void main(String args[])
    {
        List<Integer> l1=new ArrayList<>();
        for(int i=1;i<15;i++)
        {
            l1.add(i);
        }
        List<Integer> l2=l1.stream().
                filter(n->n%2==0).
                collect(Collectors.toList());
        System.out.println(l2);
    }
}
