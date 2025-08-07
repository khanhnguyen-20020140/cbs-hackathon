package com.raven.springbootmanytomany.decorators;


import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SpringCollectionUtilsExample {
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("A", "B", "C");
        List<String> list2 = Arrays.asList("B", "C", "D");

        // Null-safe check
        System.out.println("Is list1 empty? " + CollectionUtils.isEmpty(list1));

        // Contains any
        System.out.println("Contains any? " + CollectionUtils.containsAny(list1, list2));

        // Find first match
        System.out.println("First match: " + CollectionUtils.findFirstMatch(list1, list2));

        String[] array = {};

        // Convert to a modifiable List
        List<String> list = new ArrayList<>(Arrays.asList(array));

        System.out.println(CollectionUtils.isEmpty(list));
        list.add("123");
        System.out.println(list);

//        List<String> list = new ArrayList<>();
//        list.add("A");
//        list.add("B");
//        list.add("C");
//
//        // Convert to Array
//        String[] array = list.toArray(new String[0]);
//
//        System.out.println("Array: " + Arrays.toString(array));
    }
}
