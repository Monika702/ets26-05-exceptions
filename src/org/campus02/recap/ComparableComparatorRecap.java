package org.campus02.recap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ComparableComparatorRecap {

    public static void main(String[] args) {

        ArrayList<Integer> integers = new ArrayList<>();
        integers.add(2);
        integers.add(1);
        integers.add(5);
        integers.add(2);

        System.out.println(integers);
        // Collections -> Hilfsklasse zum sortieren
        Collections.sort(integers); // sortierung in der natürlichen Reihenfolge -> Comparable
        System.out.println(integers);

        ArrayList<String> strings = new ArrayList<>();
        strings.add("hallo");
        strings.add("Hallo");
        strings.add("Hamburg");
        strings.add("Berlin");

        System.out.println(strings);
        Collections.sort(strings);
        System.out.println(strings);
        // Sortieren mit Comparator
        //Collections.sort(strings, new StringIgnoreCaseComparator());
        strings.sort(new StringIgnoreCaseComparator());
        System.out.println(strings);


        Apple[] apples = {
                new Apple("red", 200),
                new Apple("green", 500),
                new Apple("green", 300),
        };

        // Hilsfklasse Arrays für Sortierung
        Arrays.sort(apples);
        System.out.println(Arrays.toString(apples));
        Arrays.sort(apples, new AppleColorDescWeightAscComparator());
        System.out.println(Arrays.toString(apples));

    }
}
