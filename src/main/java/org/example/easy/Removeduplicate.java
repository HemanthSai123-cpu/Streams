package org.example.easy;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Removeduplicate {
    public static void main(String args[])
    {
        List<Integer> lp1= Arrays.asList(1,22,3,4,5,78,78,22,1);
        List<Integer> lp2=lp1.stream().distinct()
                .collect(Collectors.toList());
        System.out.println("Unique elements in list is " +lp2);
        Set<Integer> seen=new HashSet<>();
        List<Integer> lp3=lp1.stream().filter(n-> !seen.add(n)).
                          collect(Collectors.toList());
        System.out.println("duplicate list is" +lp3);


    }
}
