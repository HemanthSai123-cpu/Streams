package org.example.easy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sortlistusinglength {
    public static void main(String args[])
    {
            List<Integer> le1= Arrays.asList(1,8,7,4,9);
            List<Integer> le2=le1.stream().sorted((a,b)->b-a).
                               collect(Collectors.toList());
            System.out.println(le2);
            //sorted takes comparator object
        //internally it have one compare method it takes two objeccts and compare according to logic
        //a-b means for very iteration it takes 2 values
        //for ex, in first list compare(1,8) so b-a means +7 results is negeative so it takes b i.e 8 and compare(8,7) gaian b-a i.e -1  so it takes a i.e 8 like this largrest number comes at first
        //similarly a.length,b.length  it alsso happens like that, by defau;t sorted() compraes vaues in ascending order
            List<String> lq1=Arrays.asList("NAvi","livin","Uvi");
            List<String> lq2=lq1.stream().sorted((a,b)->
                                   Integer.compare(a.length(),b.length())).
                                    collect(Collectors.toList());
            System.out.println(lq2);



    }
}
