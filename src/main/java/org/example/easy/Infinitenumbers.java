package org.example.easy;

import java.util.stream.Stream;

public class Infinitenumbers {
    public static void main(String args[])
    {
        Stream<Integer> stream = Stream.iterate(1, n -> n + 2);
        stream.limit(12).forEach(n->System.out.println(n));
    }
}
