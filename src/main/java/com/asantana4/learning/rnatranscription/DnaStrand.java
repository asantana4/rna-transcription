package com.asantana4.learning.rnatranscription;


import java.util.ArrayList;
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
        complementRnaStrand = new RnaStrand(List.copyOf(dnaStrandType.transcribeDna(dnaNucleotideSequence)),
                                this);
    }

    public RnaStrand getComplementRnaStrand() {
        return complementRnaStrand;
    }

    public String dnaStrandNucleotideSequenceString() {
        StringBuilder dnaNucleotideSequence = new StringBuilder();
        for (DnaNucleotide nucleotide : this.dnaNucleotideSequence) {
            dnaNucleotideSequence.append(nucleotide.shortTitle());
        }
        return dnaNucleotideSequence.toString();
    }

    @Override
    public String toString() {
        return  "%s%n%s%n%s".formatted(dnaStrandType + " STRAND",
                                            "DNA strand: " + "\t\t" + dnaStrandNucleotideSequenceString(),
                                            "RNA complement: " + "\t" +
                                            complementRnaStrand.rnaStrandNucleotideSequenceString());
    }

    public static List<DnaNucleotide> toDnaNucleotideList(String s) {
        List<DnaNucleotide> dnaNucleotides = new ArrayList<>();
        char[] nucleotidesArray = s.toCharArray();
        for (char c : nucleotidesArray)
            for (DnaNucleotide n : DnaNucleotide.values())
                if (Character.toUpperCase(c) == n.shortTitle().charAt(0))
                    dnaNucleotides.add(n);

        return dnaNucleotides;
    }

    public static void main(String[] args) {
        DnaStrandType type = DnaStrandType.valueOf(args[1].toUpperCase());
        DnaStrand dnaStrand = new DnaStrand(toDnaNucleotideList(args[0]), type);
        System.out.println(dnaStrand);
    }
}
