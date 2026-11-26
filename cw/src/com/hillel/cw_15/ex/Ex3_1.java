package com.hillel.cw_15.ex;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Ex3_1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("meat");
        list.add("bread");
        list.add("sassage");
        Supplier<Stream<String>> stream = () -> list.stream()
                .filter(a -> a.length() < 5) // true --->
                .map(a -> a + "_map");
        stream.get().forEach(System.out::println); // run stream 1
        System.out.println("---------");
        list.add("eggs");
        stream.get().forEach(System.out::println); // run stream 2
    }
}
