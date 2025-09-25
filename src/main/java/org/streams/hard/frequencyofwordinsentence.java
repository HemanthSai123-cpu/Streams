package org.streams.hard;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class frequencyofwordinsentence {
    public static void main(String args[])
    {
        String strr1="Java is a language and Java is  is Powerful";
        LinkedHashMap<String,Long> ma1= Arrays.stream(strr1.split(" ")).
                                collect(Collectors.groupingBy(r->r,LinkedHashMap::new,Collectors.counting()));
        System.out.println(ma1);
        Optional<String> ma2=Arrays.stream(strr1.split(" ")).
             collect(Collectors.groupingBy(r->r,LinkedHashMap::new,Collectors.counting())).
             entrySet().stream().
                max(Map.Entry.comparingByValue()).
                map(Map.Entry::getKey);
        System.out.println(ma2.get());
// Arrays.stream(parameter) that parameter is array of strings,
// str1.split() returns array of strings
 // collect method returns a Linked hashmap so , i am converting into stream       /
  // using max and Map.Entry-> is a nested interface and using interface we can call static method
  //comparingValue is static method       
    }
}
