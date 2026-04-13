package com.pluralsight;

import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {

        sayHello();
        sayGoodbye();
        sayGoodMorning();
    }
    static void sayHello() {
        System.out.println("Hello, world!");
    }
    static void sayGoodbye() {
        System.out.println("Goodbye!");
    }
    static void sayGoodMorning() {
        System.out.println("Good Morning!");
    }
}
