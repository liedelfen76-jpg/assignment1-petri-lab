# Petri Lab: Grow Your First Colony

## 1. Description
Petri Lab is a Java object-oriented simulation of a microbial colony growing inside a Petri dish. The `Microbe` class encapsulates individual organism state, including species, size, generation, and energy levels, while enforcing data validation rules. The `PetriDish` class manages a fixed-capacity array of microbes, advancing the simulation step-by-step through discrete ticks where microbes consume nutrients, expend metabolic energy, divide into new generations, or die.

## 2. How to Compile and Run
Open a terminal in the project root directory and run the following commands:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests