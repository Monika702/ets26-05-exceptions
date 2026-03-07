package org.campus02.stack;

public class IntStack {

    private int[] stack;
    private int pointer;

    public IntStack(int maxSize) {
        System.out.println("maxSize = " + maxSize);
        this.stack = new int[maxSize];
        System.out.println("stack.length = " + stack.length);
        this.pointer = -1;
    }

    /**
     * Legt eine Zahl auf den Stack
     *
     * @param value die Zahl
     */
    public void push(int value) throws StackFullException {
        if (pointer == stack.length - 1) {
            throw new StackFullException("Stack is full");
        }
        pointer++;
        stack[pointer] = value;
    }

    /**
     * Nimmt eine Zahl vom Stack
     *
     * @return die heruntergenomme Zahl
     */
    public int pop() throws StackEmptyException {
        if (pointer < 0) {
            throw new StackEmptyException("Stack is empty");
        }
        int actualValue = stack[pointer];
        stack[pointer] = 0;
        pointer--;
        return actualValue;
    }
}
