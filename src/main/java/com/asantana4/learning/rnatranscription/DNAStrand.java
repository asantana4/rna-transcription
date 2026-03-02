
package com.asantana4.learning.rnatranscription;

import java.util.List;

public class  DNAStrand {
    private final List<DNANucleotide> dnaNucleotideSequence;

    public DNAStrand(List<DNANucleotide> dnaNucleotideSequence) {
        this.dnaNucleotideSequence = dnaNucleotideSequence;
    }

    public List<DNANucleotide> getDnaNucleotideSequence() {
        return dnaNucleotideSequence;
    }

    //    public DNAStrand (String dnaNucleotidesSequence) {
//        this.dnaNucleotidesSequence = dnaNucleotidesSequence.toUpperCase();
//        this.rnaComplement = new RNAComplement(transcribeRNA());
//    }
//
//
//    private record RNAComplement(String rnaNucleotidesSequence) {
//
//    }
//    private String transcribeRNA() {
//        StringBuilder rnaNucleotideSequence = new StringBuilder();
//        for (int i = 0; i < dnaNucleotidesSequence.length(); i++) {
//            char rnaNucleotide;
//            char dnaNucleotide = dnaNucleotidesSequence.toUpperCase().charAt(i);
//            switch(dnaNucleotide) {
//                case 'C' -> rnaNucleotide = 'G';
//                case 'T' -> rnaNucleotide = 'A';
//                case 'A' -> rnaNucleotide = 'U';
//                case 'G' -> rnaNucleotide = 'C';
//                default -> throw new IllegalArgumentException(
//                        "Invalid DNA nucleotide: " + dnaNucleotide
//                );
//            }
//            rnaNucleotideSequence.append(rnaNucleotide);
//        }
//        return rnaNucleotideSequence.toString();
//    }



//    @Override
//    public String toString() {
//        return """
//                %22s: %s
//                %22s: %s%n""".formatted( "DNA strand", dnaNucleotidesSequence, "Transcribed RNA strand",
//                rnaComplement.rnaNucleotidesSequence);
//    }

    /*The complement RNA strand in returned by the toString method because I needed a public method to
    return the transcribed DNA strand in order to create my 1st test for Maven.
    */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (DNANucleotide nucleotide : dnaNucleotideSequence) {
            stringBuilder.append(nucleotide.base().name().charAt(0));
        }
        return stringBuilder.toString();
    }
}

