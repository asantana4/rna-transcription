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

        dnaNucleotideList.add(DnaNucleotide.T);
        dnaNucleotideList.add(DnaNucleotide.T);
        dnaNucleotideList.add(DnaNucleotide.G);
        dnaNucleotideList.add(DnaNucleotide.C);
        dnaNucleotideList.add(DnaNucleotide.C);
        dnaNucleotideList.add(DnaNucleotide.A);
        dnaNucleotideList.add(DnaNucleotide.A);

        DnaStrand dnaStrand = new DnaStrand(dnaNucleotideList);
        String expectedToString = "%s%n%s%n%s".formatted("TEMPLATE STRAND",
                                                          "DNA strand: " + "\t\t" + "TTGCCAA",
                                                          "RNA complement: " + "\t" + "AACGGUU");
        assertEquals(expectedToString, dnaStrand.toString());


        List<DnaNucleotide> dnaNucleotideList2 = new ArrayList<>(listLength);

        dnaNucleotideList2.add(DnaNucleotide.A);
        dnaNucleotideList2.add(DnaNucleotide.A);
        dnaNucleotideList2.add(DnaNucleotide.C);
        dnaNucleotideList2.add(DnaNucleotide.G);
        dnaNucleotideList2.add(DnaNucleotide.G);
        dnaNucleotideList2.add(DnaNucleotide.T);
        dnaNucleotideList2.add(DnaNucleotide.T);

        DnaStrand dnaStrand2 = new DnaStrand(dnaNucleotideList2, DnaStrandType.CODING);
        String expectedToString2 = "%s%n%s%n%s".formatted( "CODING STRAND",
                                                                "DNA strand: " + "\t\t" + "AACGGTT",
                                                                "RNA complement: " + "\t" + "AACGGUU");
        assertEquals(expectedToString2, dnaStrand2.toString());



    }

}
