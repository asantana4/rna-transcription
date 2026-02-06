package com.alexander.learning.rnatranscription;

public class Main {

/*
Note: I have to commit and push the changes
* */

    public static void main(String[] args) {

        String dnaNucleotidesSequence = "ttgcca";
        DNAStrand dna1 = new DNAStrand(dnaNucleotidesSequence);
        System.out.println(dna1.toString());
    }
}
