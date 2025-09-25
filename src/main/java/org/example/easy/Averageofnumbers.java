package org.example.easy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

public class Averageofnumbers {
    public static void main(String args[])
    {
        List<Integer> l1= Arrays.asList(1,2,3,4,5);  //maptoInt converts object stream into primitive stream
        OptionalDouble d1= l1.stream().mapToInt(n -> n).average();
        System.out.println(d1);      //by default stream returns stream of integers so that we can't perform opeartions like sum,average so convert into promitive stream
        System.out.println(d1.getAsDouble());
    }
}

