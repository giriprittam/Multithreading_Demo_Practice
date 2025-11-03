package com.prittamit;

import java.util.concurrent.Callable;

public class ThreadDemo implements Runnable {

    public ThreadDemo() {
        super();
    }
    public ThreadDemo(String str){
        super();
    }

    @Override
    public void run() {
        System.out.println("it's my first Thread");
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        ThreadDemo td1 = new ThreadDemo();
        Thread t1 = new Thread(td1);
        Thread t2 = new Thread(new ThreadDemo(  ));
        t1.start();//it is create independent path of execution
        t2.start();


        //Disadvantage of a thread we cannot re use the Threadd object after completion of run method
        //overcome this one we come Thread pole

    }
}
