package project;

import java.util.ArrayList;


public class ProjectTests {
    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        ArrayList<FlowerObservation> training = IrisDataset.createTrainingData();
        Classifier classifier = new KNNClassifier(training);

        
        double distance = KNNClassifier.euclideanDistance(
                new FlowerObservation(1.4, 0.2), new FlowerObservation(1.5, 0.3));
        check("Euclidean distance matches sqrt(0.02)",
                Math.abs(distance - Math.sqrt(0.02)) < 1e-12);
        System.out.printf("  measured distance = %.10f cm%n", distance);

        
        ArrayList<TestObservation> evaluation = IrisDataset.createTestData();
        int correct = 0;
        for (TestObservation test : evaluation) {
            String predicted = classifier.classify(test.asUnlabeledFlower());
            if (predicted.equals(test.getExpectedSpecies())) { correct++; }
        }
        double accuracy = 100.0 * correct / evaluation.size();
        check("All ten supplied examples evaluated", evaluation.size() == 10);
        check("Accuracy formula consistent with correct count",
                Math.abs(accuracy - (100.0 * correct / 10)) < 1e-12);
        System.out.printf("  correct = %d/10; accuracy = %.2f%%%n", correct, accuracy);

        
        expectInvalid("Negative length rejected", () -> new FlowerObservation(-1, 0.2));
        expectInvalid("Zero width rejected", () -> new FlowerObservation(1.0, 0.0));
        expectInvalid("NaN length rejected", () -> new FlowerObservation(Double.NaN, 0.2));
        expectInvalid("Infinite width rejected", () -> new FlowerObservation(1.0, Double.POSITIVE_INFINITY));
        expectInvalid("Null query rejected", () -> classifier.classify(null));

       
        ArrayList<FlowerObservation> tooSmall = new ArrayList<FlowerObservation>(training.subList(0, 8));
        expectInvalid("Eight-record dataset rejected", () -> new KNNClassifier(tooSmall));
        ArrayList<FlowerObservation> withNull = new ArrayList<FlowerObservation>(training);
        withNull.set(0, null);
        expectInvalid("Null reference rejected", () -> new KNNClassifier(withNull));
        ArrayList<FlowerObservation> unlabeled = new ArrayList<FlowerObservation>(training);
        unlabeled.set(0, new FlowerObservation(1.4, 0.2));
        expectInvalid("Unlabeled reference rejected", () -> new KNNClassifier(unlabeled));

       
        FlowerObservation query = new FlowerObservation(4.65, 1.55);
        String first = classifier.classify(query);
        check("Repeated classification is deterministic",
                first.equals(classifier.classify(query)) && first.equals(classifier.classify(query)));

        
        ArrayList<FlowerObservation> tieData = makeNineWithThreeNear(
                new FlowerObservation(1.0, 1.0, "A"),
                new FlowerObservation(1.0, 1.0, "B"),
                new FlowerObservation(1.1, 1.0, "C"));
        check("Equal votes and distances use earliest reference",
                "A".equals(new KNNClassifier(tieData).classify(new FlowerObservation(1.0, 1.0))));

        
        ArrayList<FlowerObservation> majorityData = makeNineWithThreeNear(
                new FlowerObservation(1.0, 1.0, "B"),
                new FlowerObservation(1.1, 1.0, "A"),
                new FlowerObservation(1.2, 1.0, "A"));
        check("Majority vote beats single nearest neighbor",
                "A".equals(new KNNClassifier(majorityData).classify(new FlowerObservation(1.0, 1.0))));
        System.out.printf("RESULT: %d/%d checks passed.%n", passed, total);
        if (passed != total) { System.exit(1); }
    }

    private static ArrayList<FlowerObservation> makeNineWithThreeNear(
            FlowerObservation first, FlowerObservation second, FlowerObservation third) {
        ArrayList<FlowerObservation> data = new ArrayList<FlowerObservation>();
        data.add(first);
        data.add(second);
        data.add(third);
        for (int i = 0; i < 6; i++) {
            data.add(new FlowerObservation(10.0 + i, 10.0, "Far"));
        }
        return data;
    }

    private static void expectInvalid(String name, Runnable operation) {
        boolean rejected = false;
        try { operation.run(); }
        catch (IllegalArgumentException exception) { rejected = true; }
        check(name, rejected);
    }

    private static void check(String name, boolean result) {
        total++;
        if (result) { passed++; }
        System.out.println((result ? "PASS" : "FAIL") + " - " + name);
    }
}
