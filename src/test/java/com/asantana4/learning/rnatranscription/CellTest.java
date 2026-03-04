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

        dnaNucleotideList.add(DNANucleotide.THYMINE);
        dnaNucleotideList.add(DNANucleotide.THYMINE);
        dnaNucleotideList.add(DNANucleotide.GUANINE);
        dnaNucleotideList.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList.add(DNANucleotide.CYTOSINE);
        dnaNucleotideList.add(DNANucleotide.ADENINE);
        dnaNucleotideList.add(DNANucleotide.ADENINE);

        Cell skinCell = new Cell ("Skin cell", dnaNucleotideList);
        String expectedToString = "%s%n%s".formatted("TTGCCAA", "AACGGUU");

        assertEquals(expectedToString, skinCell.toString());
    }

}
