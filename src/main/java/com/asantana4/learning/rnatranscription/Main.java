package com.asantana4.learning.rnatranscription;
import java.util.Random;

/*
Working on RNATranscriberTest. Now, I have to run the Maven test (probably after I commit
the changes).
* */
public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            System.out.println(random.nextInt(4));
        }

    }
}
