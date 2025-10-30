package com.example;

public class NamePrinter {

    public void printName(String name) {
        System.out.println("Name: " + name);
    }

    public void printMyName() {
        System.out.println("Name: " + "202235069 shimsewon");
    }

    public static void main(String[] args) {
        NamePrinter printer = new NamePrinter();
        printer.printName("Alice");
    }

}



