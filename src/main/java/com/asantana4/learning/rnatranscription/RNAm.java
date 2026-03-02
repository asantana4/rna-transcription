package com.asantana4.learning.rnatranscription;

import java.util.List;
public class RNAm {

    private final List<RNANucleotide> rnaNucleotideSequence;

    public RNAm(List<RNANucleotide> rnaNucleotideSequence) {
        this.rnaNucleotideSequence = rnaNucleotideSequence;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (RNANucleotide nucleotide : rnaNucleotideSequence) {
            stringBuilder.append(nucleotide.base().name().charAt(0));
        }
        return stringBuilder.toString();
    }
}
