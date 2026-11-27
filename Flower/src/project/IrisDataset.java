package project;

import java.util.ArrayList;


public final class IrisDataset {
    private IrisDataset() { }

    public static ArrayList<FlowerObservation> createTrainingData() {
        ArrayList<FlowerObservation> data = new ArrayList<FlowerObservation>();
        
        add(data, 1.4, 0.2, "Setosa");
        add(data, 1.5, 0.2, "Setosa");
        add(data, 1.3, 0.2, "Setosa");
        add(data, 1.6, 0.4, "Setosa");
        add(data, 1.4, 0.3, "Setosa");
        add(data, 1.7, 0.4, "Setosa");
        add(data, 1.5, 0.1, "Setosa");
        add(data, 1.4, 0.1, "Setosa");
        add(data, 1.6, 0.2, "Setosa");
        add(data, 1.3, 0.3, "Setosa");
        add(data, 1.5, 0.3, "Setosa");
        
        add(data, 4.5, 1.5, "Versicolor");
        add(data, 4.1, 1.3, "Versicolor");
        add(data, 4.7, 1.4, "Versicolor");
        add(data, 4.0, 1.3, "Versicolor");
        add(data, 4.4, 1.4, "Versicolor");
        add(data, 4.6, 1.5, "Versicolor");
        add(data, 4.2, 1.2, "Versicolor");
        add(data, 4.8, 1.8, "Versicolor");
        add(data, 4.3, 1.3, "Versicolor");
        add(data, 4.9, 1.5, "Versicolor");
        add(data, 4.5, 1.6, "Versicolor");
        // R23-R32: Virginica
        add(data, 5.3, 1.9, "Virginica");
        add(data, 5.9, 2.1, "Virginica");
        add(data, 5.1, 1.8, "Virginica");
        add(data, 5.5, 2.1, "Virginica");
        add(data, 5.0, 1.9, "Virginica");
        add(data, 5.8, 2.2, "Virginica");
        add(data, 5.2, 2.0, "Virginica");
        add(data, 5.7, 2.0, "Virginica");
        add(data, 5.4, 2.3, "Virginica");
        add(data, 5.6, 2.1, "Virginica");
        return data;
    }

    private static void add(ArrayList<FlowerObservation> data, double length, double width, String label) {
        data.add(new FlowerObservation(length, width, label));
    }

    public static ArrayList<TestObservation> createTestData() {
        ArrayList<TestObservation> tests = new ArrayList<TestObservation>();
        tests.add(new TestObservation("T1", 1.4, 0.25, "Setosa"));
        tests.add(new TestObservation("T2", 1.6, 0.3, "Setosa"));
        tests.add(new TestObservation("T3", 1.2, 0.2, "Setosa"));
        tests.add(new TestObservation("T4", 4.3, 1.4, "Versicolor"));
        tests.add(new TestObservation("T5", 4.6, 1.6, "Versicolor"));
        tests.add(new TestObservation("T6", 4.8, 1.6, "Versicolor"));
        tests.add(new TestObservation("T7", 5.2, 1.9, "Virginica"));
        tests.add(new TestObservation("T8", 5.6, 2.2, "Virginica"));
        tests.add(new TestObservation("T9", 5.9, 2.3, "Virginica"));
        tests.add(new TestObservation("T10", 5.4, 2.0, "Virginica"));
        return tests;
    }
}
