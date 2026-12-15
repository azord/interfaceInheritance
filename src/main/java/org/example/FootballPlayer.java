package org.example;

public class FootballPlayer implements Athlete {

    public String compete(String sportType){
        return "Competing with other teams";
    }

    public void run() {
        System.out.println("Player is running for ball");
    }
}
