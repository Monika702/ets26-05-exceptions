package org.campus02.stack;

public class IntStackDemo {

    public static void main(String[] args) {
        IntStack stack = new IntStack(2);
        try {
            //stack.pop();
            stack.push(1);
            stack.push(2);
            stack.push(3);
            int value = stack.pop();
            System.out.println(value);
        } catch (StackFullException | StackEmptyException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            // spezifische Exception vor der allgemeinen
            System.out.printf("Bin eine Exception -> Basisklasse");
        }
//        catch (StackEmptyException e) {
//            System.out.println("Stack ist leer!");
//            e.printStackTrace();
//        } catch (StackFullException e) {
//            System.out.println("Stack ist voll!");
//            e.printStackTrace();
//        }
    }
}
