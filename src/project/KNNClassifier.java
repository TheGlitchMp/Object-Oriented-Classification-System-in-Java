package project;

import java.util.ArrayList;
import java.util.List;


public class KNNClassifier implements Classifier {
    private static final int K = 3;
    private static final int MIN_DATASET_SIZE = 9;

    private final ArrayList<FlowerObservation> referenceData;

    
    private static class Neighbor {
        private final FlowerObservation flower;
        private final double distance;
        private final int datasetIndex;

        private Neighbor(FlowerObservation flower, double distance, int datasetIndex) {
            this.flower = flower;
            this.distance = distance;
            this.datasetIndex = datasetIndex;
        }
    }

    public KNNClassifier(List<FlowerObservation> referenceData) {
        if (referenceData == null || referenceData.size() < MIN_DATASET_SIZE) {
            throw new IllegalArgumentException("Reference dataset must contain at least 9 observations.");
        }
        this.referenceData = new ArrayList<FlowerObservation>();
        for (FlowerObservation flower : referenceData) {
            if (flower == null || flower.getSpecies() == null) {
                throw new IllegalArgumentException("Reference observations must be non-null and labeled.");
            }
            this.referenceData.add(flower);
        }
    }

    public static double euclideanDistance(FlowerObservation first, FlowerObservation second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Distance requires two non-null observations.");
        }
        double lengthDifference = first.getPetalLength() - second.getPetalLength();
        double widthDifference = first.getPetalWidth() - second.getPetalWidth();
        return Math.sqrt(lengthDifference * lengthDifference + widthDifference * widthDifference);
    }

   
    private static void insertIfNearer(ArrayList<Neighbor> nearest, Neighbor candidate) {
        int position = 0;
        while (position < nearest.size()) {
            Neighbor current = nearest.get(position);
            int distanceOrder = Double.compare(candidate.distance, current.distance);
            if (distanceOrder < 0 ||
                    (distanceOrder == 0 && candidate.datasetIndex < current.datasetIndex)) {
                break;
            }
            position++;
        }
        if (position < K) {
            nearest.add(position, candidate);
            if (nearest.size() > K) {
                nearest.remove(K);
            }
        }
    }

    @Override
    public String classify(FlowerObservation observation) {
        if (observation == null) {
            throw new IllegalArgumentException("Cannot classify a null observation.");
        }
        ArrayList<Neighbor> nearest = new ArrayList<Neighbor>();
        for (int i = 0; i < referenceData.size(); i++) {
            FlowerObservation candidate = referenceData.get(i);
            double distance = euclideanDistance(observation, candidate);
            insertIfNearer(nearest, new Neighbor(candidate, distance, i));
        }

        
        String predictedSpecies = null;
        int mostVotes = -1;
        for (int i = 0; i < nearest.size(); i++) {
            String species = nearest.get(i).flower.getSpecies();
            int votes = 0;
            for (int j = 0; j < nearest.size(); j++) {
                if (species.equals(nearest.get(j).flower.getSpecies())) {
                    votes++;
                }
            }
            if (votes > mostVotes) {
                mostVotes = votes;
                predictedSpecies = species;
            }
        }
        return predictedSpecies;
    }
}
