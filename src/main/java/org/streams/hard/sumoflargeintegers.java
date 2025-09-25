package org.streams.hard;

import javax.print.attribute.IntegerSyntax;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class sumoflargeintegers {
    public static void main(String args[])
    {
        List<Integer> li1= IntStream.rangeClosed(1,5).boxed().collect(Collectors.toList());
        int sum=li1.parallelStream().mapToInt(n->n).sum();
        System.out.println(sum);
    }
}
