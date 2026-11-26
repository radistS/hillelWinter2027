package com.hillel.cw_15.stream_cont;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class MinMaxStream {
    public static void main(String[] args) {
        Integer min = Stream.of(1,3,4,2,9,5,6,1,5)
                .min(Integer::compareTo).get( );

        Integer max = Stream.of(1,3,4,2,9,5,6,1,5)
                .max(Integer::compareTo).get();

        List<Object> list = Stream.empty().toList();

        System.out.println(list.size());

        System.out.println(min);
        System.out.println(max);

        Optional<Integer> minOpt = Stream.of(1,3,4,2,9,5,6,1,5)
            .filter(i -> i > 15)
            .min(Integer::compareTo);

        System.out.println(minOpt.isEmpty());
        System.out.println(minOpt.isPresent());
    }
}
