package org.campus02.stack;

public class IntStack {

    private int[] stack;
    private int pointer;

    public IntStack(int maxSize) {
        this.stack = new int[maxSize];
        this.pointer = -1;
    }

    /**
     * Legt eine Zahl auf den Stack
     *
     * @param value die Zahl
     */
    public void push(int value) {
        pointer++;
        stack[pointer] = value;
    }

    /**
     * Nimmt eine Zahl vom Stack
     *
     * @return die heruntergenomme Zahl
     */
    public int pop() {
        int actualValue = stack[pointer];
        stack[pointer] = 0;
        pointer--;
        return actualValue;
    }
}
