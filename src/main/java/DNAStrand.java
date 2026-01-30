public class  DNAStrand {
    private String dnaNucleotidesSequence;
    private RNAComplement rnaComplement;

    public DNAStrand (String dnaNucleotidesSequence) {
        this.dnaNucleotidesSequence = dnaNucleotidesSequence.toUpperCase();
        this.rnaComplement = new RNAComplement(transcribeRNA());
    }


    private record RNAComplement(String rnaNucleotidesSequence) {

    }
    private String transcribeRNA() {
        StringBuilder rnaNucleotideSequence = new StringBuilder();
        for (int i = 0; i < dnaNucleotidesSequence.length(); i++) {
            char rnaNucleotide;
            char dnaNucleotide = dnaNucleotidesSequence.toUpperCase().charAt(i);
            switch(dnaNucleotide) {
                case 'C' -> rnaNucleotide = 'G';
                case 'T' -> rnaNucleotide = 'A';
                case 'A' -> rnaNucleotide = 'U';
                case 'G' -> rnaNucleotide = 'C';
                default -> throw new IllegalArgumentException(
                        "Invalid DNA nucleotide: " + dnaNucleotide
                );
            }
            rnaNucleotideSequence.append(rnaNucleotide);
        }
        return rnaNucleotideSequence.toString();
    }



    @Override
    public String toString() {
        return """
                %22s: %s
                %22s: %s%n""".formatted( "DNA strand", dnaNucleotidesSequence, "Transcribed RNA strand",
                rnaComplement.rnaNucleotidesSequence);
    }
}

