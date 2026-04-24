# Fawry Quantum Internship Challenge

This is my submission for the Quantum Car challenge. 

## How to Run
Simply compile and run the `Main.java` file. It contains straightforward test scenarios demonstrating all the required constraints, dynamic engine replacement, and the hybrid engine switching logic.

### Commands

**To Compile:**
From the root directory, run:
```bash
javac src/com/fawry/quantum/*.java
```

**To Run:**
From the root directory, run:
```bash
java -cp src com.fawry.quantum.Main
```

## Design Architecture
I focused on the "Simple Design" requirement while maintaining clean OOP concepts:
* **Strategy Pattern:** Used for `GasEngine` and `ElectricEngine` to make them easily interchangeable at runtime.
* **Composite Pattern:** Used in the `HybridEngine` to cleanly manage both internal engines based on the 50 km/h rule without using messy inheritance.
* **Factory Pattern:** Used the `CarFactory` to centralize object creation and the engine swapping mechanism.
