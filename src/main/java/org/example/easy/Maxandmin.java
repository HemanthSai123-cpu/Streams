package org.example.easy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Maxandmin {
    public static void main(String args[])
    {
        List<Integer> l1= Arrays.asList(11,2,33,4,5,-1);
        Optional<Integer> max = l1.stream().max((a, b)->a-b);
        System.out.println(max);
        Optional<Integer> min = l1.stream().min((a, b)->a-b);
        System.out.println(min);
        max.ifPresent(m -> System.out.println("Maximum number: " + m)); // Output: 19
        min.ifPresent(m -> System.out.println("Minimum number: " + m));

    }
}
