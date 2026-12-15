package org.example;

public interface Mammale extends Animal {
    String breed();

    default void methodA() {
        System.out.println("Doing Something");
    }
}
