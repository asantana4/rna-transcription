package com.asantana4.learning.rnatranscription;

import java.util.List;

public class Cell {

    private final String cellName;
    private final DNAStrand dnaStrand;
    private final RNAm rnaM;

    public Cell(String cellName, List<DNANucleotide> dnaNucleotideSequence) {
        this(cellName, dnaNucleotideSequence, true);
    }

    public Cell(String cellName, List<DNANucleotide> dnaNucleotideSequence, boolean isATemplateStrand) {
        this.cellName = cellName;
        dnaStrand = new DNAStrand(dnaNucleotideSequence, isATemplateStrand);
        rnaM = new RNAm(transcribeRNA(dnaNucleotideSequence));
    }

    public DNAStrand getDnaStrand() {
        return dnaStrand;
    }

    public RNAm getRnaM() {
        return rnaM;
    }

    private List<RNANucleotide> transcribeRNA(List<DNANucleotide> dnaNucleotideSequence) {
        RNANucleotide rnaNucleotide;
        RNANucleotide[] rnaNucleotideArray = new RNANucleotide[dnaNucleotideSequence.size()];
        int index = 0;
        for (DNANucleotide dnaNucleotide: dnaNucleotideSequence) {

            switch(dnaNucleotide) {
                case CYTOSINE -> rnaNucleotide = dnaStrand.isATemplateStrand? RNANucleotide.GUANINE :
                                    RNANucleotide.CYTOSINE;
                case THYMINE -> rnaNucleotide = dnaStrand.isATemplateStrand? RNANucleotide.ADENINE:
                        RNANucleotide.URACIL;
                case ADENINE -> rnaNucleotide = dnaStrand.isATemplateStrand? RNANucleotide.URACIL :
                        RNANucleotide.ADENINE;
                case GUANINE -> rnaNucleotide = dnaStrand.isATemplateStrand? RNANucleotide.CYTOSINE :
                        RNANucleotide.GUANINE;
                default -> throw new IllegalArgumentException(
                        "Invalid DNA nucleotide: " + dnaNucleotide.name());

            }
            rnaNucleotideArray[index] = rnaNucleotide;
            index++;
        }
        return List.of(rnaNucleotideArray);
    }




    static class  DNAStrand {
            private final List<DNANucleotide> dnaNucleotideSequence;
            private final boolean isATemplateStrand;


            private DNAStrand(List<DNANucleotide> dnaNucleotideSequence, boolean isATemplateStrand) {
                this.dnaNucleotideSequence = dnaNucleotideSequence;
                this.isATemplateStrand = isATemplateStrand;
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

     static class RNAm {

            private final List<RNANucleotide> rnaNucleotideSequence;

            private RNAm(List<RNANucleotide> rnaNucleotideSequence) {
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
