package com.asantana4.learning.rnatranscription;


import java.util.List;

public class DnaStrand {

    private final List<DnaNucleotide> dnaNucleotideSequence;
    private final DnaStrandType dnaStrandType;
    private final RnaStrand complementRnaStrand;

    public DnaStrand(List<DnaNucleotide> dnaNucleotideSequence) {
        this(dnaNucleotideSequence, DnaStrandType.TEMPLATE);
    }
    public DnaStrand(List<DnaNucleotide> dnaNucleotideSequence, DnaStrandType dnaStrandType) {
        this.dnaNucleotideSequence = List.copyOf(dnaNucleotideSequence);
        this.dnaStrandType = dnaStrandType;
        complementRnaStrand = new RnaStrand(List.copyOf(dnaStrandType.transcribe(dnaNucleotideSequence)),
                                this);
    }

    public RnaStrand getComplementRnaStrand() {
        return complementRnaStrand;
    }

    @Override
    public String toString() {
        StringBuilder dnaNucleotideSequence = new StringBuilder();
        for (DnaNucleotide nucleotide : this.dnaNucleotideSequence) {
            dnaNucleotideSequence.append(nucleotide.shortTitle());
        }
        return  "%s%n%s".formatted("DNA strand: " + "\t" + dnaNucleotideSequence,
                                         "RNA complement: " + "\t" + complementRnaStrand);
    }
}
