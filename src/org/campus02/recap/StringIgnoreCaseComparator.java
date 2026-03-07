package org.campus02.recap;

import java.util.Comparator;

public class StringIgnoreCaseComparator implements Comparator<String> {
    @Override
    public int compare(String o1, String o2) {
        // vergleich von o1 = H und o2 = h
        // toLowerCase() => o1 = h und o2 = h
        //return o1.toLowerCase().compareTo(o2.toLowerCase());
        return o1.compareToIgnoreCase(o2);
    }
}
