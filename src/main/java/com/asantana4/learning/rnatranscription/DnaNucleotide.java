package com.asantana4.learning.rnatranscription;

public enum DnaNucleotide {

    ADENINE("A", RnaNucleotide.URACIL, RnaNucleotide.ADENINE),
    CYTOSINE("C", RnaNucleotide.GUANINE, RnaNucleotide.CYTOSINE),
    GUANINE("G", RnaNucleotide.CYTOSINE, RnaNucleotide.GUANINE),
    THYMINE("T", RnaNucleotide.ADENINE, RnaNucleotide.URACIL);

    private final RnaNucleotide templateStrandRnaComplement;
    private final RnaNucleotide codingStrandRnaComplement;
    private final String shortTitle;

    DnaNucleotide(String shortTitle, RnaNucleotide templateStrandRnaComplement,
                          RnaNucleotide codingStrandRnaComplement) {
        this.shortTitle = shortTitle;
        this.templateStrandRnaComplement = templateStrandRnaComplement;
        this.codingStrandRnaComplement = codingStrandRnaComplement;
    }

    public DnaNucleotide DnaComplement() {
        return switch (this) {
            case ADENINE -> THYMINE;
            case CYTOSINE -> GUANINE;
            case GUANINE -> CYTOSINE;
            case THYMINE -> ADENINE;
        };
    }

    public RnaNucleotide templateStrandRnaComplement() {
        return templateStrandRnaComplement;
    }

    public RnaNucleotide codingStrandRnaComplement() {
        return codingStrandRnaComplement;
    }

    public String shortTitle() {
        return shortTitle;
    }



}

