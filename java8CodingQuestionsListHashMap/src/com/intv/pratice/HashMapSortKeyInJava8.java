package com.intv.pratice;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapSortKeyInJava8 {

    public static void main (String [] args){

       Map<Integer,String> map=new HashMap<Integer,String>();
       map.put(41,"tyram1");
        map.put(71,"qwram1");
        map.put(81,"tyram1");
        map.put(91,"asram1");
        map.put(51,"asram1");
        map.put(41,"fgram1");
        Map<Integer,String>tmap=new TreeMap<Integer,String>(map);
        tmap.entrySet().forEach((x)->System.out.println(x.getKey()+"..."+x.getValue()));

    }


}
