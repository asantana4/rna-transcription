package com.asantana4.learning.rnatranscription;

public enum DnaNucleotide {

    A("Adenine", RnaNucleotide.U, RnaNucleotide.A),
    C("Cytosine", RnaNucleotide.G, RnaNucleotide.C),
    G("Guanine", RnaNucleotide.C, RnaNucleotide.G),
    T("Thymine", RnaNucleotide.A, RnaNucleotide.U);

    private final RnaNucleotide templateStrandRnaComplement;
    private final RnaNucleotide codingStrandRnaComplement;
    private final String title;

    DnaNucleotide(String title, RnaNucleotide templateStrandRnaComplement,
                  RnaNucleotide codingStrandRnaComplement) {
        this.title = title;
        this.templateStrandRnaComplement = templateStrandRnaComplement;
        this.codingStrandRnaComplement = codingStrandRnaComplement;
    }

    public DnaNucleotide DnaComplement() {
        return switch (this) {
            case A -> T;
            case C -> G;
            case G -> C;
            case T -> A;
        };
    }

    public RnaNucleotide templateStrandRnaComplement() {
        return templateStrandRnaComplement;
    }

    public RnaNucleotide codingStrandRnaComplement() {
        return codingStrandRnaComplement;
    }

    public String title() {
        return title;
    }
}

