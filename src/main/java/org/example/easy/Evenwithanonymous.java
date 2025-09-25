package org.example.easy;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Evenwithanonymous {
    public static void main(String args[])
    {
        List<Integer> l3= Arrays.asList(1,2,22,45,66);
        Stream<Integer> s3=l3.stream();
        Stream<Integer> s4=s3.filter(new Predicate<Integer>() {
            @Override
            public boolean test(Integer n) {
                if (n % 2 == 0)
                    return true;
                return false;
            }
        });

        List<Integer> l5=s4.collect(Collectors.toList());
        System.out.println(l5);

    }
}
