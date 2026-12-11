package Collections;

import java.util.HashSet;
import java.util.Set;

public class ThreadwithHashset {
    static void main(String[] args) throws InterruptedException {

        Set<Integer>  threadset= new HashSet<>();

        System.out.println(Thread.currentThread().getName());

        Runnable task=()->
        {
         for(int i=0;i<20;i++)
         {
             threadset.add(i);
         }
        };

        Thread t1=new Thread(task);
        Thread t2= new Thread(task);
        Thread t3= new Thread(()->{
            System.out.println(Thread.currentThread().getName());
        });

        t3.start();
        t3.join();
        t1.start();
        t2.start();

        System.out.println("Thread completed");



    }
}
