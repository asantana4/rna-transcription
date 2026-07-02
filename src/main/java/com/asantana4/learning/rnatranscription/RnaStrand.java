package com.asantana4.learning.rnatranscription;

import java.util.List;

public record RnaStrand(List<RnaNucleotide> rnaNucleotideSequence, DnaStrand sourceDnaStrand){

    public RnaStrand {
        rnaNucleotideSequence = List.copyOf(rnaNucleotideSequence);
    }
    public String rnaStrandNucleotideSequenceString() {
        StringBuilder dnaNucleotideSequence = new StringBuilder();
        for (RnaNucleotide nucleotide : rnaNucleotideSequence) {
            dnaNucleotideSequence.append(nucleotide.name());
        }
        return dnaNucleotideSequence.toString();
    }

    @Override
    public String toString() {
        return  "%s%n%s%n".formatted("RNA strand: " + "\t\t" + rnaStrandNucleotideSequenceString(),
                                            "Source DNA strand: " + "\t" +
                                            sourceDnaStrand.dnaStrandNucleotideSequenceString());
    }
}
