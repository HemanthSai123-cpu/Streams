package org.example.easy;

import java.net.Inet4Address;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Secondhighest {
    public static void main(String args[])
    {
        List<Integer> lk1= Arrays.asList(1,22,87,3);
        Optional<Integer> r1=lk1.stream().sorted((a,b)->b-a).skip(1).findFirst();
        System.out.println(r1);

    }
}
