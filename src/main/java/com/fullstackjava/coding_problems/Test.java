package com.fullstackjava.coding_problems;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Test {

 public static void main(String[] args) {
     
    int arr[] = {99,98,97,96,95,94,93,92,99,92}; 

    List<Integer> mList = List.of(99,98,97,96,95,94,93,92,99,92);

    mList.stream().distinct().sorted(java.util.Collections.reverseOrder()).skip(2).findAny().ifPresent(System.out::print);
    mList.stream().distinct().sorted(java.util.Collections.reverseOrder()).skip(2).findAny().ifPresent(System.out::print);
    
    }
//String str ="Java is a programming language"
}

