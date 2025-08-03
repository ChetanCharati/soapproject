package com.example.soapproject;

import java.sql.SQLOutput;
import java.util.function.Consumer;

interface Demo {
    void printHello();
}

public class PracticeApp {

    Consumer<String> strConsumer = a -> System.out.println("Consumer : "+a);

    static Demo demoImp = new Demo(){

        public void printHello(){
            System.out.println("Hello Chetan");
        }
    };

    public static void main(String[] args) {
        Demo d = PracticeApp.demoImp;
        d.printHello();
    }
}

