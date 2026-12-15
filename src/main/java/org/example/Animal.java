package org.example;

public interface Animal {
    void eat();

    default void methodA() {
        System.out.println("Doing A");
    }
}
