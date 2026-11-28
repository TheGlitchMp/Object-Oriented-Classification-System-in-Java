package project;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Classifier classifier = new KNNClassifier(IrisDataset.createTrainingData());
        evaluate(classifier, IrisDataset.createTestData());
        if (args.length > 0 && args[0].equals("--evaluate")) {
            return; 
        }
        classifyInteractively(classifier);
    }

    public static void evaluate(Classifier classifier, ArrayList<TestObservation> tests) {
        int correct = 0;
        System.out.println("Flower Classification (k = 3)");
        System.out.println("Reference observations: 32 | Test observations: " + tests.size());
        System.out.printf("%-4s %-8s %-8s %-13s %-13s %s%n",
                "ID", "Length", "Width", "Predicted", "Known", "Result");
        for (TestObservation test : tests) {
            String predicted = classifier.classify(test.asUnlabeledFlower());
            boolean isCorrect = predicted.equals(test.getExpectedSpecies());
            if (isCorrect) {
                correct++;
            }
            System.out.printf("%-4s %-8.2f %-8.2f %-13s %-13s %s%n",
                    test.getId(), test.getPetalLength(), test.getPetalWidth(),
                    predicted, test.getExpectedSpecies(), isCorrect ? "CORRECT" : "INCORRECT");
        }
        double accuracy = 100.0 * correct / tests.size();
        System.out.printf("Correct predictions: %d/%d | Accuracy: %.2f%%%n%n",
                correct, tests.size(), accuracy);
    }

    private static void classifyInteractively(Classifier classifier) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a new flower or type q to quit.");
        while (true) {
            System.out.print("Petal length (cm): ");
            if (!input.hasNextLine()) { return; }
            String lengthText = input.nextLine().trim();
            if (lengthText.equalsIgnoreCase("q")) { return; }
            System.out.print("Petal width (cm): ");
            if (!input.hasNextLine()) { return; }
            String widthText = input.nextLine().trim();
            if (widthText.equalsIgnoreCase("q")) { return; }
            try {
                double length = Double.parseDouble(lengthText);
                double width = Double.parseDouble(widthText);
                FlowerObservation unknown = new FlowerObservation(length, width);
                System.out.printf("Measurements: length %.2f cm, width %.2f cm%n", length, width);
                System.out.println("Predicted species: " + classifier.classify(unknown));
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input: please enter numeric measurements.");
            } catch (IllegalArgumentException exception) {
                System.out.println("Invalid input: " + exception.getMessage());
            }
            System.out.println();
            input.close();
        }
        
    }
}
