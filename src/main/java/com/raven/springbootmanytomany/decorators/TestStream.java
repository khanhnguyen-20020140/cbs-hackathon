package com.raven.springbootmanytomany.decorators;

import org.springframework.lang.Nullable;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

public class TestStream {

    public static <T> T findValueOfType(Collection<?> collection, @Nullable Class<T> type) {
        if (CollectionUtils.isEmpty(collection)) {
            return null;
        } else {
            T value = null;

            for(Object element : collection) {
                if (type.isInstance(element)) {
                    if (value != null) {
                        return null;
                    }
                    value = (T)element;
                    return value;
                }
            }

            return value;
        }
    }


    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>(Arrays.asList("1", "b", "c", "d", "e", "f", "g", "h"));
//        Iterator<String> iterator = stringList.iterator();
//
//        while (iterator.hasNext()) {
//            System.out.println(iterator.next());
//        }
//        iterator = stringList.iterator();
//        while (iterator.hasNext()) {
//            System.out.println(iterator.next());
//        }

        String[] a = new String[]{"1"};
        String list =findValueOfType(stringList,String.class);
        System.out.println(list);


        List<Object> objects = Arrays.asList("Hello", 42, 3.14, "World", 99);

        // Find the first Integer in the collection
        Integer intValue = findValueOfType(objects, Integer.class);
        System.out.println("First Integer value: " + intValue);

        // Find the first String in the collection
        String stringValue = findValueOfType(objects, String.class);
        System.out.println("First String value: " + stringValue);

    }
}
