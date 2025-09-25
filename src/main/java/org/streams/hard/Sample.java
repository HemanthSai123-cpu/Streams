package org.streams.hard;

import java.util.Arrays;
import java.util.List;

public class Sample {
    public static void main(String args[])
    {
        List<Integer> iu1= Arrays.asList(1,2,7,6,5);
        Integer re=iu1.stream().reduce();
    }
}
//?