package com.asantana4.learning.rnatranscription;

public enum DnaNucleotide {

    ADENINE("A", RnaNucleotide.URACIL),
    CYTOSINE("C", RnaNucleotide.GUANINE),
    GUANINE("G", RnaNucleotide.CYTOSINE),
    THYMINE("T", RnaNucleotide.ADENINE);


    private final RnaNucleotide RnaComplement;
    private final String shortTitle;

    private DnaNucleotide(String shortTitle, RnaNucleotide RnaComplement) {
        this.shortTitle = shortTitle;
        this.RnaComplement = RnaComplement;
    }

    public DnaNucleotide DnaCompliment() {
        return switch (this) {
            case ADENINE -> THYMINE;
            case CYTOSINE -> GUANINE;
            case GUANINE -> CYTOSINE;
            case THYMINE -> ADENINE;
            default -> throw new AssertionError("Unknown nucleotide: " + this);

        };
    }

    public RnaNucleotide RnaCompliment() {
        return RnaComplement;
    }

    public String shortTitle() {
        return shortTitle;
    }



}

