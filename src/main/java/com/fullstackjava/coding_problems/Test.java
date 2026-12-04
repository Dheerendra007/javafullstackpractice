package com.fullstackjava.coding_problems;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Test implements Runnable {

    Thread t1 = new Thread(this, "Thread-1");
    Thread t2 = new Thread(this, "Thread-2");
    List<Character> list = List.of('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z');

    
    @Override
    public void run() {
        for (int i = 0; i < 36; i++) {
           System.out.println(i);
             System.out.println(list.get(i % list.size()));
            try {
                t1.sleep(1000);
                t2.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Thread is running");

    }

 public static void main(String[] args) {
       // Test test = new Test();
       // test.t1.start();
        //test.t2.start();
         String str ="Java is a programming language";
   List<String> mainList = List.of(str.split(" "));
   Map<String,Long> mMap = mainList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.toList().toString().length()));
  System.out.println(mMap);
  System.out.println(mMap.entrySet().stream().filter(s->s.getValue()>1).findFirst().orElse(null));
System.out.println(mMap.entrySet().stream().filter(s->s.getValue()>1).findFirst().orElse(null).getKey());

    }
//String str ="Java is a programming language"
}


