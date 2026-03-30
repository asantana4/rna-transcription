package com.asantana4.learning.rnatranscription;

import java.util.ArrayList;
import java.util.List;

public class DnaStrand {

    private final List<DnaNucleotide> dnaNucleotideSequence;
    private final boolean isATemplateStrand;
    private final RnaStrand complementRnaStrand;

    public DnaStrand(List<DnaNucleotide> dnaNucleotideSequence) {
        this(dnaNucleotideSequence, true);
    }
    public DnaStrand(List<DnaNucleotide> dnaNucleotideSequence, boolean isATemplateStrand) {
        this.dnaNucleotideSequence = List.copyOf(dnaNucleotideSequence);
        this.isATemplateStrand = isATemplateStrand;
        complementRnaStrand = new RnaStrand(List.copyOf(transcribeComplementRna()), this);
    }

    private  List<RnaNucleotide> transcribeComplementRna() {
        List<RnaNucleotide> rnaSequence = new ArrayList<>(dnaNucleotideSequence.size());
        for (DnaNucleotide dnaN: dnaNucleotideSequence)
            rnaSequence.add(dnaN.RnaCompliment());

        return rnaSequence;
    }



    @Override
    public String toString() {
        StringBuilder nucleotideShortTitleSequence = new StringBuilder();
        for (DnaNucleotide nucleotide : dnaNucleotideSequence) {
            nucleotideShortTitleSequence.append(nucleotide.shortTitle());
        }
        return  "%s%n%s".formatted(nucleotideShortTitleSequence, complementRnaStrand);
    }
}
