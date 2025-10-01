package io.github.nathanjrussell;

import io.github.nathanjrussell.dmvinfo.passenger.ford.FordModel;
import io.github.nathanjrussell.dmvinfo.passenger.ford.Models;



public class Main {
    public static void simpleExample(int param) throws OhNo {
        //this has to be a positive integer
        if (param < 0) {
            throw new OhNo("Parameter cannot be negative: " + param);
        }
        System.out.println("Everything worked fine");
    }

    public static void main(String[] args) {
        FordModel vehicle = new FordModel(
                "1FTFW1E50JFA12345",
                2018,
                Models.F150
        );
//        System.out.println(vehicle);
        try {
            simpleExample(-2);
        } catch (IllegalArgumentException | OhNo e) {
            System.out.println("Caught an IllegalArgumentException: " + e.getMessage());
        }
    }
}