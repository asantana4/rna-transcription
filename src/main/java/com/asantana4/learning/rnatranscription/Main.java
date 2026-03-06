package com.asantana4.learning.rnatranscription;
import java.util.ArrayList;
import java.util.List;

/*
I am working of class Cell. I have to prepare the test for cases where the DNA strand is
the coding strand.
 */
public class Main {

    public static void main(String[] args) {
        int listLength = 7;
        List<DNANucleotide> dnaNucleotideList = new ArrayList<>(listLength);
        List<DNANucleotide> dnaNucleotideList2 = new ArrayList<>(listLength);

        dnaNucleotideList.add(DNANucleotide.THYMINE);
        dnaNucleotideList.add(DNANucleotide.THYMINE);
        dnaNucleotideList.add(DNANucleotide.GUANINE);
        dnaNucleotideList.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList.add(DNANucleotide.ADENINE);
        dnaNucleotideList.add(DNANucleotide.ADENINE);

        dnaNucleotideList2.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList2.add(DNANucleotide.GUANINE);
        dnaNucleotideList2.add(DNANucleotide.THYMINE);
        dnaNucleotideList2.add(DNANucleotide.ADENINE);
        dnaNucleotideList2.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList2.add(DNANucleotide.THYMINE);
        dnaNucleotideList2.add(DNANucleotide.ADENINE);


    }
}
