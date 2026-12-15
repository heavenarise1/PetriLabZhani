Petri Lab: Grow Your First Colony

1. What the program does
This is a Java console simulation of a microbe colony living inside a Petri dish.
 Each microbe has its own name, species, size, generation, and energy level.
 Every tick, microbes spend energy based on their size, gain energy when fed,
divide into daughter cells when their energy reaches 80 or more, or die if their energy drops to zero.
The PetriDish class stores microbes in a fixed-size array, moves time forward tick by tick,
 tracks the strongest microbe and average energy, and removes dead cells.
3. How to compile and run
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
4. Screenshots
Main simulation output
PetriTests output
5. Questions & Bug Report
Why is there no setter for species, energy, and generation?
A microbe keeps the same biological species for its entire life, so species is final.
 Energy and generation are controlled strictly by the simulation rules:
 energy only changes through eat(), live(), and divide(),
and generation only increases when a daughter cell is born.
Exposing public setters would allow external code to break these rules.
Why does tick() save before, even though a daughter (energy <= 50) could not divide in its first tick anyway?
New daughter cells are added to the array starting from index before during step 3 (divide()).
 Saving before ensures the loops only process microbes that were already in the dish at the start of the tick,
 so a newly created daughter does not immediately run live() or divide() in the same tick it was born.
One bug I met and how I fixed it:
In eat(int food), adding energy += food;
directly caused an int overflow into negative values when tested with Integer.MAX_VALUE instead of capping at 100.
I fixed it by checking if (food >= 100 - energy) before adding so energy safely caps at 100.
7. AI Use
Used Gemini to double-check edge cases like Integer.MAX_VALUE overflow in eat() and Double.NaN validation in setSize(),
 and to help structure the test cases in PetriTests.java. All code was reviewed, tested, and verified manually.
