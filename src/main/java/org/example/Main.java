package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Valid count:"+Methods.totalValid());
        System.out.println("Passed:"+Methods.passCount());
        System.out.println("Failed:"+Methods.failCount());
        System.out.println("Invalid count:"+Methods.invalidCount());
        Methods.breakdown();
    }
}