package com.lesson.one;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class exercice1 {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        //Basic: Convert a list of numbers, keeping only the even numbers
        List<Integer> evenNumbers = list.stream().filter(nbre -> nbre % 2 == 0).toList();
        System.out.println(evenNumbers);
    }



}
