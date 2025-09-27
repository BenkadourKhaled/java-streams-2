package com.lesson.one;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class exemple1 {

    public static void main(String[] args) {
        // Approche traditionnelle (impérative)

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        List<String> result = new ArrayList<>();
        for(String name : names) {
            if(name.length() > 4) {
                result.add(name.toUpperCase());
            }
        }
        System.out.println(result);
        System.out.println("--------------------------------");
        // Approche Stream (déclarative)
        List<String> streamResult = names.stream()
                .filter(name -> name.length() > 4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(streamResult);
    }

}
