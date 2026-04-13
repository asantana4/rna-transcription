# RNA Transcription


A simple Java application that determines and returns the RNA complement (as a String) of a given DNA sequence entered (as a String).

---
## About the project


This project is based on the “RNA Transcription” exercise from Exercism (Java track). It represents my own implementation of the problem. 

Exercise link: https://exercism.org/tracks/java/exercises/rna-transcription


### Background

DNA consists of two strands:
- **Template strand** – the strand used as a reference to synthesize RNA
- **Coding strand** – the strand complementary to the template strand

During transcription, RNA is synthesized from the **template strand**, producing a complementary **mRNA** sequence.

This program demonstrates how both:
- a DNA **template strand**, and
- a DNA **coding strand**

can be transcribed into the corresponding **mRNA sequence**.


### Nucleotides

DNA nucleotides: `A`, `C`, `G`, `T`  
RNA nucleotides: `A`, `C`, `G`, `U`


### Transcription rules

#### Template strand → mRNA
- G → C
- C → G
- T → A
- A → U

#### Coding strand → mRNA
- G → G
- C → C
- T → U
- A → A

The program applies these rules to generate the RNA sequence from a given DNA strand.

---
## Built with

- Java 17
- Maven
- JUnit Jupiter (JUnit 5.10.1)

---

## Development environment

- IntelliJ IDEA (used during development)

---

## Getting started

### Prerequisites

- Java 17 or later
- Maven 3.8+  
  (or an IDE with built-in Maven support, such as IntelliJ IDEA)

### Getting the Project 

1. Clone the repository:
```bash
git clone https://github.com/asantana4/rna-transcription.git
cd rna-transcription
```

2. Alternatively, download the repository as a ZIP file and extract it


### Running the project

You can run the tests or execute the program from the command line using Maven.


#### Run tests

```bash
mvn test
```

This will compile the project and run all tests located in
src/test/java. 


#### Run the program
```bash
mvn exec:java -Dexec.args="<String DNA sequence> <strand type: template | coding>"
```

Example:
```bash
mvn exec:java -Dexec.args="ACGT template"
```

This will transcribe the DNA sequence "ACGT" using a template strand.

---
## Usage

The program applies RNA transcription rules to a DNA strand provided as input and generates the corresponding RNA strand.

It prints:
- the type of DNA strand
- the original DNA sequence
- the resulting RNA complement

### Example

#### Template strand

When the DNA sequence `CCTAGT` is provided with the strand type `template`, the program outputs:

```
TEMPLATE STRAND
DNA strand:             CCTAGT
RNA complement:         GGAUCA
```

#### Coding strand

When the DNA sequence `CCTAGT` is provided with the strand type `coding`, the program outputs:

```
CODING STRAND
DNA strand:             CCTAGT
RNA complement:         CCUAGU
```

### Explanation

The RNA sequence is always generated based on the **template strand**.

Because the DNA coding strand and the mRNA strand are complements of the DNA template strand, it is also possible to generate the mRNA sequence by using the same nucleotide sequence as the coding strand and replacing every occurrence 
of `T` (Thymine) with `U` (Uracil). This works because the coding strand has the same sequence as the mRNA, except that RNA uses `U` instead of `T`.

Using the previous example:

- Coding strand:                            `CCTAGT`
- RNA complement:                           `CCUAGU`
- Template strand:                          `GGATCA`

---
## Learning goals

This project is a small Java program created to practice core programming and problem-solving skills. This project focuses on core logic and string manipulation rather than user input or error handling. The project is intended as a learning exercise rather than a production-ready application.

---
## Feedback

Open to suggestions and improvements.

---