package com.intv.pratice;

import java.util.*;
import java.util.stream.Collectors;

public class HashMapSortValueWithJava8 {
    public static void main(String [] args){
        Map<Integer,String > map=new HashMap<Integer,String>();
        map.put(41,"tyram1");
        map.put(71,"qwram1");
        map.put(81,"tyram1");
        map.put(91,"asram1");
        map.put(51,"asram1");
        map.put(41,"fgram1");

        Set<Map.Entry<Integer,String>> set=map.entrySet();

        List<Map.Entry<Integer,String>> list=new ArrayList<Map.Entry<Integer,String>>(set);
        list.stream().sorted((x,y)->x.getValue().compareTo(y.getValue())).forEach(m->System.out.println(m.getKey()+".."+m.getValue()));


        list.stream().sorted(((x,y)->x.getValue().compareTo(y.getValue()))).forEach(System.out::println);



    }
}
