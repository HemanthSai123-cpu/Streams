package org.streams.hard;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Sumoftransactionpercustomer {
    public static void main(String args[])
    {
        List<Transaction> lt1= Arrays.asList(new Transaction("Alice",100),
                new Transaction("Babu",200),
                new Transaction("Babu",320),
        new Transaction("Alice",100));

        LinkedHashMap<String,Integer> si1=lt1.stream().collect(Collectors.groupingBy(c->c.name,LinkedHashMap::new,Collectors.summingInt(p->p.amount)));
        System.out.println(si1);


    }
}
class Transaction{
    String name;
    Integer amount;
    Transaction(String name,Integer amount)
    {
        this.name=name;
        this.amount=amount;
    }
    @Override
    public String toString()
    {
        return name+"->"+amount;
    }
}
