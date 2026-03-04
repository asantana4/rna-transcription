package com.asantana4.learning.rnatranscription;
import java.util.Random;

/*
Working on simplifying the project by eliminating some irrelevant classes such as Phosphate
and Ribose.
* */
public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            System.out.println(random.nextInt(4));
        }

    }
}
