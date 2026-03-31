package com.asantana4.learning.rnatranscription;

public enum RnaNucleotide {
    ADENINE("A", DnaNucleotide.THYMINE),
    CYTOSINE("C", DnaNucleotide.GUANINE),
    GUANINE("G", DnaNucleotide.CYTOSINE),
    URACIL("U", DnaNucleotide.ADENINE);

    private final DnaNucleotide DnaComplement;
    private final String shortTitle;

    private RnaNucleotide(String shortTitle, DnaNucleotide DnaComplement) {
        this.shortTitle = shortTitle;
        this.DnaComplement = DnaComplement;
    }



    public DnaNucleotide DnaComplement() {
        return DnaComplement;
    }



    public String shortTitle() {
        return shortTitle;
    }

}
