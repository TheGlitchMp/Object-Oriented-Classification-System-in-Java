package project;


public class FlowerObservation {
    private final double petalLength;
    private final double petalWidth;
    private final String species;

    public FlowerObservation(double petalLength, double petalWidth, String species) {
        validatePositiveMeasurement(petalLength, "Petal length");
        validatePositiveMeasurement(petalWidth, "Petal width");
        if (species != null && species.isEmpty()) {
            throw new IllegalArgumentException("Species cannot be blank.");
        }
        this.petalLength = petalLength;
        this.petalWidth = petalWidth;
        this.species = species;
    }

    public FlowerObservation(double petalLength, double petalWidth) {
        this(petalLength, petalWidth, null);
    }

    private static void validatePositiveMeasurement(double value, String name) {
        if (value <= 0 || Double.isInfinite(value)|| Double.isNaN(value)) {
            throw new IllegalArgumentException(name + " must be a positive number");
        }
    }

    public double getPetalLength() {
        return petalLength;
    }

    public double getPetalWidth() {
        return petalWidth;
    }

    public String getSpecies() {
        return species;
    }
}
