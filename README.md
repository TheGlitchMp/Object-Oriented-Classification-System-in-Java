# Object-Oriented Classification System in Java

**Course:** CSC245 – Fall 2026  
**Student:** Mohamad Mortada  

## Project Description

This project implements a K-Nearest Neighbors (KNN) classification system using Java.

The program classifies flowers into three species: Setosa, Versicolor, and Virginica, based on two measurements: petal length and petal width.

It uses Euclidean distance to find the three closest flowers and predicts the species based on the majority vote of those neighbors.

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList
- K-Nearest Neighbors (KNN) algorithm

## Project Structure

All Java source files are located in `src/project/`.

| File | Description |
|---|---|
| `FlowerObservation.java` | Stores flower measurements and species. |
| `Classifier.java` | Defines the classification interface. |
| `KNNClassifier.java` | Implements the KNN algorithm. |
| `IrisDataset.java` | Provides the training and test data. |
| `TestObservation.java` | Stores test flowers and their expected species. |
| `Main.java` | Runs the main program. |
| `ProjectTests.java` | Runs tests to check the program. |

## Requirements

- Java JDK 21 or later

## How to Compile

Open the terminal in the main project directory and run:

```bash
javac -d out src/project/*.java
```

## How to compile and run

```bash
git clone https://github.com/TheGlitchMp/Object-Oriented-Classification-System-in-Java.git
cd Object-Oriented-Classification-System-in-Java

mkdir -p out
javac -d out src/project/*.java
```

Run the main program (evaluates the 10 supplied test observations, then
asks for a new flower; type `q` to quit):

```bash
java -cp out project.Main
```

Evaluate only, without the interactive prompt:

```bash
java -cp out project.Main --evaluate
```

Run the project tests (Section 6 checks):

```bash
java -cp out project.ProjectTests
```
## Running the Project in Eclipse

1. Open Eclipse IDE.
2. Select **File → Import**.
3. Choose **General → Existing Projects into Workspace**.
4. Select the folder containing the downloaded project.
5. Make sure the project is selected and click **Finish**.
6. In the Package Explorer, open `src → project`.
7. Right-click `ProjectTests.java`.
8. Select **Run As → Java Application**.

Make sure Java is configured correctly in Eclipse before running the project.

**Main class:** `project.Main`

## Testing

The project includes tests for:

- Euclidean distance calculation.
- Classification accuracy.
- Invalid measurements and inputs.
- Null and unlabeled reference observations.
- Repeated classification.
- Equal votes and distance ties.
- Majority voting.

**Latest test result: 14/14 checks passed.**

## Notes

This project was developed as part of the CSC245 course project at the Lebanese American University (LAU).
