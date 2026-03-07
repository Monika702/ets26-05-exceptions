package org.campus02.lv;

public class ExceptionsDemo {

    public static void main(String[] args) {

        System.out.println("Programm Start");
        // Business Logic -> Programmablauf

        try {
            // Codeteil, wo eine Ausnahemsituation auftretten kann
            System.out.println("TRY Block gestartet");
            System.out.println(3 / 0);
            System.out.println("TRY Block beendet");
        } catch (Exception e) {
            System.out.println("CATCH Block gestartet");
            System.out.println("Wir haben auf Exception reagiert");
            e.printStackTrace();
        } finally {
            System.out.println("FINALLY: werde immer aufgerufen");
        }


        try {
            callDoSomething();
        } catch (Exception exception) {
            System.out.println("bin im catch von doSomething");
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }

        System.out.println("Programm Ende");

    }

    public static void callDoSomething() throws Exception {
        doSomething();
    }


    public static void doSomething() throws Exception {
        System.out.println("Do something");
        throw new Exception("Fehler in der doSomething");
    }
}
