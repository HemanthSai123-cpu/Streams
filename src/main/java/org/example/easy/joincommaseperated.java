package org.example.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class joincommaseperated {
    public static void main(String args[])
    {
        List<String> lw1=new ArrayList<>();
        lw1.add("Navin");
        lw1.add("pavan");
        String lw2=lw1.stream().collect(Collectors.joining(","));
        System.out.println(lw2);

    }
}
