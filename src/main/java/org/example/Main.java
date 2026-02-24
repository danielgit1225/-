package org.example;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        RemoveDuplicates kg = new RemoveDuplicates();
        List<String> list = List.of("яблоко", "банан", "яблоко", "апельсин", "банан", "киви");
        System.out.println(kg.removeDuplicates(list));

    }
}
