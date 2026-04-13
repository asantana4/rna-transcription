package com.asantana4.learning.rnatranscription;

import java.util.ArrayList;
import java.util.List;

enum DnaStrandType {

    CODING {
        @Override
        public List<RnaNucleotide> transcribeDna(List<DnaNucleotide> dnaNucleotides) {
            List<RnaNucleotide> rnaSequence = new ArrayList<>(dnaNucleotides.size());
            for (DnaNucleotide dnaN: dnaNucleotides) {
                rnaSequence.add(dnaN.codingStrandRnaComplement());
            }
            return rnaSequence;
        }
    },
    TEMPLATE {
        @Override
        public List<RnaNucleotide> transcribeDna(List<DnaNucleotide> dnaNucleotides) {
            List<RnaNucleotide> rnaSequence = new ArrayList<>(dnaNucleotides.size());
            for (DnaNucleotide dnaN: dnaNucleotides) {
                rnaSequence.add(dnaN.templateStrandRnaComplement());
            }

            return rnaSequence;
        }
    };
    public abstract List<RnaNucleotide> transcribeDna(List<DnaNucleotide> dnaNucleotides);
}
