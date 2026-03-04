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

        DNAStrand dnaStrand = new DNAStrand(List.copyOf(dnaNucleotideList));
        RNAm rnaStrand = Cell.transcribeRNA(dnaStrand);


        assertEquals("AACGGUU", rnaStrand.toString());
    }

}
