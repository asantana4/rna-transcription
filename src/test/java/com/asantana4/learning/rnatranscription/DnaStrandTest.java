package com.asantana4.learning.rnatranscription;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class DnaStrandTest {

    @Test
    void transcribeDnaToRna() {

        int listLength = 7;
        List<DnaNucleotide> dnaNucleotideList = new ArrayList<>(listLength);

        dnaNucleotideList.add(DnaNucleotide.THYMINE);
        dnaNucleotideList.add(DnaNucleotide.THYMINE);
        dnaNucleotideList.add(DnaNucleotide.GUANINE);
        dnaNucleotideList.add(DnaNucleotide.CYTOSINE);
        dnaNucleotideList.add(DnaNucleotide.CYTOSINE);
        dnaNucleotideList.add(DnaNucleotide.ADENINE);
        dnaNucleotideList.add(DnaNucleotide.ADENINE);

        DnaStrand dnaStrand = new DnaStrand(dnaNucleotideList);
        String expectedToString = "%s%n%s%n%s".formatted("TEMPLATE STRAND",
                                                          "DNA strand: " + "\t\t" + "TTGCCAA",
                                                          "RNA complement: " + "\t" + "AACGGUU");
        assertEquals(expectedToString, dnaStrand.toString());


        List<DnaNucleotide> dnaNucleotideList2 = new ArrayList<>(listLength);

        dnaNucleotideList2.add(DnaNucleotide.ADENINE);
        dnaNucleotideList2.add(DnaNucleotide.ADENINE);
        dnaNucleotideList2.add(DnaNucleotide.CYTOSINE);
        dnaNucleotideList2.add(DnaNucleotide.GUANINE);
        dnaNucleotideList2.add(DnaNucleotide.GUANINE);
        dnaNucleotideList2.add(DnaNucleotide.THYMINE);
        dnaNucleotideList2.add(DnaNucleotide.THYMINE);

        DnaStrand dnaStrand2 = new DnaStrand(dnaNucleotideList2, DnaStrandType.CODING);
        String expectedToString2 = "%s%n%s%n%s".formatted( "CODING STRAND",
                                                                "DNA strand: " + "\t\t" + "AACGGTT",
                                                                "RNA complement: " + "\t" + "AACGGUU");
        assertEquals(expectedToString2, dnaStrand2.toString());



    }

}
