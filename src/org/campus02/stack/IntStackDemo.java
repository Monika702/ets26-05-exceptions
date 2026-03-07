package org.campus02.stack;

public class IntStackDemo {

    public static void main(String[] args) {
        IntStack stack = new IntStack(2);

        stack.push(1);
        stack.push(2);
        int value = stack.pop();
        System.out.println(value);
    }
}
