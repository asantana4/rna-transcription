package com.asantana4.learning.rnatranscription;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class CellTest {

    @Test
    void transcribeDNAToRNA() {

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

        dnaNucleotideList2.add(DNANucleotide.ADENINE);
        dnaNucleotideList2.add(DNANucleotide.ADENINE);
        dnaNucleotideList2.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList2.add(DNANucleotide.GUANINE);
        dnaNucleotideList2.add(DNANucleotide.GUANINE);
        dnaNucleotideList2.add(DNANucleotide.THYMINE);
        dnaNucleotideList2.add(DNANucleotide.THYMINE);



        Cell skinCell = new Cell ("Skin cell", dnaNucleotideList);
        Cell skinCell2 = new Cell ("Skin cell", dnaNucleotideList2, false);
        String expectedToString = "%s%n%s".formatted("TTGCCAA", "AACGGUU");
        String expectedToString2 = "%s%n%s".formatted("AACGGTT", "AACGGUU");
        assertEquals(expectedToString, skinCell.toString());
        assertEquals(expectedToString2, skinCell2.toString());
    }

}
