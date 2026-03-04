package com.asantana4.learning.rnatranscription;

import java.util.List;

public class Cell {

    private final String cellName;
    private final DNAStrand dnaStrand;
    private final RNAm rnaM;

    public Cell(String cellName, List<DNANucleotide> dnaNucleotideSequence) {
        this.cellName = cellName;
        this.dnaStrand = new DNAStrand(dnaNucleotideSequence);
        rnaM = new RNAm(transcribeRNA(dnaNucleotideSequence));
    }


    public static List<RNANucleotide> transcribeRNA(List<DNANucleotide> dnaNucleotideSequence) {
        RNANucleotide rnaNucleotide;
        RNANucleotide[] rnaNucleotideArray = new RNANucleotide[dnaNucleotideSequence.size()];
        int index = 0;
        for (DNANucleotide dnaNucleotide: dnaNucleotideSequence) {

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
        return List.of(rnaNucleotideArray);
    }




    class  DNAStrand {
            private final List<DNANucleotide> dnaNucleotideSequence;

            DNAStrand(List<DNANucleotide> dnaNucleotideSequence) {
                this.dnaNucleotideSequence = dnaNucleotideSequence;
            }

            public List<DNANucleotide> getDnaNucleotideSequence() {
                return dnaNucleotideSequence;
            }


            @Override
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                for (DNANucleotide nucleotide : dnaNucleotideSequence) {
                    stringBuilder.append(nucleotide.name().charAt(0));
                }
                return stringBuilder.toString();
            }
        }

     class RNAm {

            private final List<RNANucleotide> rnaNucleotideSequence;

            RNAm(List<RNANucleotide> rnaNucleotideSequence) {
                this.rnaNucleotideSequence = rnaNucleotideSequence;
            }

            @Override
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                for (RNANucleotide nucleotide : rnaNucleotideSequence) {
                    stringBuilder.append(nucleotide.name().charAt(0));
                }
                return stringBuilder.toString();
            }
        }

    @Override
    public String toString() {
        return "%s%n%s".formatted(dnaStrand, rnaM);
    }
}
