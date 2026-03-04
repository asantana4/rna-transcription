package com.asantana4.learning.rnatranscription;

import java.util.List;

public class Cell {

    private final String cellName;
    private final DNAStrand dnaStrand;
    private final RNAm rnaM;

    public Cell(String cellName, DNAStrand dnaStrand) {
        this.cellName = cellName;
        this.dnaStrand = dnaStrand;
        rnaM = transcribeRNA(dnaStrand);
    }

    public static RNAm transcribeRNA(DNAStrand dnaStrand) {
        RNANucleotide rnaNucleotide;
        RNANucleotide[] rnaNucleotideArray = new RNANucleotide[dnaStrand.getDnaNucleotideSequence().size()];
        int index = 0;
        for (DNANucleotide dnaNucleotide: dnaStrand.getDnaNucleotideSequence()) {

            switch(dnaNucleotide) {
                case CYTOSINE -> rnaNucleotide = RNANucleotide.GUANINE;
                case THYMINE -> rnaNucleotide = RNANucleotide.ADENINE;
                case ADENINE -> rnaNucleotide = RNANucleotide.URACIL;
                case GUANINE -> rnaNucleotide = RNANucleotide.CYTOSINE;
                default -> throw new IllegalArgumentException(
                        "Invalid DNA nucleotide: " + dnaNucleotide.name());

            }
            rnaNucleotideArray[index] = rnaNucleotide;
            index++;
        }
        return new RNAm(List.of(rnaNucleotideArray));
    }

    @Override
    public String toString() {
//        Random random = new Random();
//        Deoxyribose deoxyribose = new Deoxyribose();
//        Phosphate phosphate = new Phosphate();
//        DNANucleotide[] dnaBaseArray = DNANucleotide.values();
//
//        DNANucleotide[] dnaNucleotideArray = new DNANucleotide[7];
//
//        for (int i = 0; i < 7; i++) {
//            DNANucleotide dnaBase = dnaBaseArray[random.nextInt(4)];
//            dnaNucleotideArray[i] = new DNANucleotide(dnaBase, deoxyribose, phosphate);
//        }
//        DNAStrand dnaStrand = new DNAStrand(List.of(dnaNucleotideArray));
//
//
//        return "";



        return "";
    }
}
