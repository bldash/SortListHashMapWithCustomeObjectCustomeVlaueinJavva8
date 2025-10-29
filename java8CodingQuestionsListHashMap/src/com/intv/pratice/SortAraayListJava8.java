package com.intv.pratice;

import java.util.ArrayList;
import java.util.List;

public class SortAraayListJava8 {
    public static void main(String [] args){
        List<Integer> list=new ArrayList<>();
        list.add(945);
        list.add(425);
        list.add(915);
        list.add(735);
        list.add(345);
        list.stream().sorted().forEach(System.out::println);


        List<String > list2=new ArrayList<String>();
        list2.add("erram1");
        list2.add("xcram1");
        list2.add("tyram1");
        list2.add("zxram1");
        list2.add("tyram1");

        list2.stream().sorted().forEach(System.out::println);
    }



}
