package org.streams.hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class listoflistsintosinglelist {
    public static void main(String args[])
    {
        List<List<Integer>> lo1= Arrays.asList(Arrays.asList(1,2,3,4,5),Arrays.asList(7,8),
                                         Arrays.asList(9,8));
        List<Integer> lo2=lo1.stream().flatMap(y-> y.stream()).
                               collect(Collectors.toList());
        System.out.println(lo2);
    }
}
