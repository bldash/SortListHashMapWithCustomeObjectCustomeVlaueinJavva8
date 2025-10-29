package com.intv.pratice;

import java.util.*;

public class SortHashMapKeyAndValuwithCustomObjectinJava8 {

    public static void main(String [] args){
        Customer customer1=new Customer (16,"yuram1","tybhadrak1");
        Customer customer2=new Customer (61,"erram1","tybhadrak1");
        Customer customer3=new Customer (71,"uiram1","ghbhadrak1");
        Customer customer4=new Customer (41,"yhram1","yubhadrak1");
        Customer customer5=new Customer (31,"zdram1","uibhadrak1");


        Product product1=new Product(97,"fgmobile","ertysamsung");
        Product product2=new Product(87,"rtmobile","ertysamsung");
        Product product4=new Product(57,"uigmobile","wrtysamsung");
        Product product5=new Product(37,"zdfgmobile","yutysamsung");
        Product product6=new Product(67,"rtfgmobile","iutysamsung");
        Product product3=new Product(97,"ygmobile","grtysamsung");
   Map<Customer,Product> map=new HashMap<Customer,Product>();
   map.put(customer1,product1);
   map.put(customer2,product2);
   map.put(customer3,product3);
   map.put(customer4,product4);
   map.put(customer5,product5);

   Set<Map.Entry<Customer,Product>> set=map.entrySet();

   List<Map.Entry<Customer,Product>> list=new ArrayList<>(set);

  list.stream().sorted((x,y)->x.getKey().getId()-y.getKey().getId()).forEach(System.out::println);
list.stream().sorted((x,y)->x.getKey().getName().compareTo(y.getKey().getName())).forEach(System.out::println);
list.stream().sorted((x,y)->x.getValue().getId()-y.getValue().getId()).forEach(a->System.out.println(a.getKey()+".."+a.getValue()));
Collections.sort(list,(a,b)->a.getValue().getName().compareTo(b.getValue().getName()));
list.forEach(x->System.out.println(x.getKey()+"..."+x.getValue()));

    }
}
