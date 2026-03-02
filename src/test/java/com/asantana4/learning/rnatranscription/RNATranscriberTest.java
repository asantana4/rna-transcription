package com.asantana4.learning.rnatranscription;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class RNATranscriberTest {

    @Test
    void transcribeDNAToRNA() {
        Deoxyribose deoxyRibose = new Deoxyribose();
        Phosphate phosphate = new Phosphate();
        int listLength = 7;
        List<DNANucleotide> dnaNucleotideList = new ArrayList<>(listLength);

        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.THYMINE, deoxyRibose, phosphate));
        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.THYMINE, deoxyRibose, phosphate));
        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.GUANINE, deoxyRibose, phosphate));
        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.CYTOSINE, deoxyRibose, phosphate));
        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.CYTOSINE, deoxyRibose, phosphate));
        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.ADENINE, deoxyRibose, phosphate));
        dnaNucleotideList.add(new DNANucleotide(DNANitrogenousBase.ADENINE, deoxyRibose, phosphate));

        DNAStrand dnaStrand = new DNAStrand(List.copyOf(dnaNucleotideList));
        List<RNANucleotide> rnaNucleotides = RNATranscriber.transcribeRNA(dnaStrand);
        StringBuilder stringBuilder = new StringBuilder();
        for (RNANucleotide nucleotide : rnaNucleotides) {
            stringBuilder.append(nucleotide.base().name().charAt(0));
        }




        assertEquals("AACGGUU", stringBuilder.toString());
    }

}
