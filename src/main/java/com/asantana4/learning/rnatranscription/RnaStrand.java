package com.asantana4.learning.rnatranscription;

import java.util.List;

public record RnaStrand(List<RnaNucleotide> rnaNucleotideSequence, DnaStrand sourceDnaStrand){




    @Override
    public String toString() {
        StringBuilder nucleotideShortTitleSequence = new StringBuilder();
        for (RnaNucleotide nucleotide : rnaNucleotideSequence) {
            nucleotideShortTitleSequence.append(nucleotide.shortTitle());
        }
        return nucleotideShortTitleSequence.toString();
    }

}
