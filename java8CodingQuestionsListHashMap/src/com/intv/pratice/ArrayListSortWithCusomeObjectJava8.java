package com.intv.pratice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayListSortWithCusomeObjectJava8 {

    public static void main(String [] args){
        Product product1=new Product(31,"rmmobile" ,"iijhyu");
        Product product2=new Product(28,"iomobile" ,"miuyt");
        Product product3=new Product(56,"xcmobile" ,"bikju");
        Product product4=new Product(16,"iumobile" ,"zoip");
        List<Product> list=new ArrayList<Product>();
        list.add(product1);
        list.add(product2);
        list.add(product3);
        list.add(product4);

        Collections.sort(list ,(a, b)->a.getId()-b.getId());

        Collections.sort(list,(a,b)->a.getName().compareTo(b.getName()));
        list.forEach(System.out::println);

        list.forEach(System.out::println);
    }
}
