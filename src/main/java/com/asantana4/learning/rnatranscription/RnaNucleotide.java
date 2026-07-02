package com.asantana4.learning.rnatranscription;

public enum RnaNucleotide {
    A("Adenine", DnaNucleotide.T),
    C("Cytosine", DnaNucleotide.G),
    G("Guanine", DnaNucleotide.C),
    U("Uracil", DnaNucleotide.A);

    private final DnaNucleotide DnaComplement;
    private final String title;

    RnaNucleotide(String title, DnaNucleotide DnaComplement) {
        this.title = title;
        this.DnaComplement = DnaComplement;
    }

    public DnaNucleotide DnaComplement() {
        return DnaComplement;
    }

    public String title() {
        return title;
    }
}
