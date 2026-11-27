package project;


public class TestObservation {
    private final String id;
    private final double petalLength;
    private final double petalWidth;
    private final String expectedSpecies;

    public TestObservation(String id, double petalLength, double petalWidth, String expectedSpecies) {
        if (id == null || id.trim().isEmpty() ||
                expectedSpecies == null || expectedSpecies.trim().isEmpty()) {
            throw new IllegalArgumentException("Test ID and expected species are required.");
        }
       
        new FlowerObservation(petalLength, petalWidth);
        this.id = id;
        this.petalLength = petalLength;
        this.petalWidth = petalWidth;
        this.expectedSpecies = expectedSpecies;
    }

    public String getId() { return id; }
    public double getPetalLength() { return petalLength; }
    public double getPetalWidth() { return petalWidth; }
    public String getExpectedSpecies() { return expectedSpecies; }

    public FlowerObservation asUnlabeledFlower() {
        return new FlowerObservation(petalLength, petalWidth);
    }
}
