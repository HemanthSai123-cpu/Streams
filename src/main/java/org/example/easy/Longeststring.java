package org.example.easy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Longeststring {
    public static void main(String args[])
    {
        List<String> lt1= Arrays.asList("NAvin","Punim","putinnanuninu","janninin");
        Optional<String> str1=lt1.stream().sorted((a, b)->Integer.compare(b.length(),a.length())).
                    findFirst();
        System.out.println(str1.get());
        Optional<String> str2=lt1.stream().
                max((a,b)->Integer.compare(a.length(),b.length()));
        System.out.println(str2);
    }
}
