package com.asantana4.learning.rnatranscription;

import java.util.List;

public record RnaStrand(List<RnaNucleotide> rnaNucleotideSequence, DnaStrand sourceDnaStrand){




    @Override
    public String toString() {
        StringBuilder rnaNucleotideSequence = new StringBuilder();
        for (RnaNucleotide nucleotide : this.rnaNucleotideSequence) {
            rnaNucleotideSequence.append(nucleotide.shortTitle());
        }
        return rnaNucleotideSequence.toString();
    }

}
