package com.alexander.learning.rnatranscription;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class DNAStrandTest {

    @Test
    void transcribeDNAToRNA() {
        DNAStrand dnaStrand = new DNAStrand("ttgcca");
        String rnaStrandSequence = dnaStrand.toString();

        assertEquals("AACGGU", rnaStrandSequence);
    }

}
