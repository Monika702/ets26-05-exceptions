package org.campus02.recap;

import java.util.Comparator;

public class AppleColorDescWeightAscComparator implements Comparator<Apple> {
    @Override
    public int compare(Apple o1, Apple o2) {
        int res = o2.getColor().compareTo(o1.getColor());
        if (res == 0) {
            return Integer.compare(o1.getWeight(), o2.getWeight());
        }
        return res;
    }
}
