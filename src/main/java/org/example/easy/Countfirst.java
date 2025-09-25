package org.example.easy;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

//count first non repetive charcter in a string
public class Countfirst {
    public static void main(String args[]) {
        String s = "lellrweta";
        Character  res = s.chars().       //this method returns ASCII values
                mapToObj(c -> (char) c).   //this converts ASCII values into Stream of characters
                collect(Collectors.groupingBy(c -> c,  //use this to create a linked hash map
                () -> new LinkedHashMap<>(),     //above line is used to define key for this hashmap, that key is the character itself that is why self mapped c->c
                Collectors.counting())).   //count each of char and stores that count into corresponding value
                entrySet().stream().    //entryset() returns whole linkedhashmap & convert into stream
                filter(e -> e.getValue() == 1).
                map(e -> e.getKey()).
                findFirst().
                orElse(null);
        System.out.println(res);
    }
}
