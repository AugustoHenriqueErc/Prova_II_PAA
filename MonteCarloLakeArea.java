import java.util.Random;

public class MonteCarloLakeArea {

    static final double SQUARE_AREA = 16.0;
    static final double EXACT_AREA = Math.sqrt(3);

    // Triangle vertices
    static final double[] A = {1.0, 1.0};
    static final double[] B = {3.0, 1.0};
    static final double[] C = {2.0, 1.0 + Math.sqrt(3)};

    /**
     * Computes the cross-product sign used in the point-in-triangle test.
     */
    static double sign(double[] p, double[] v1, double[] v2) {
        return (p[0] - v2[0]) * (v1[1] - v2[1])
             - (v1[0] - v2[0]) * (p[1] - v2[1]);
    }

    /**
     * Returns true if the point (x, y) lies inside the triangle.
     */
    static boolean isInsideTriangle(double x, double y) {

        double[] p = {x, y};

        double d1 = sign(p, A, B);
        double d2 = sign(p, B, C);
        double d3 = sign(p, C, A);

        boolean hasNegative = (d1 < 0) || (d2 < 0) || (d3 < 0);
        boolean hasPositive = (d1 > 0) || (d2 > 0) || (d3 > 0);

        return !(hasNegative && hasPositive);
    }

    /**
     * Performs a single Monte Carlo simulation.
     */
    static double monteCarloSimulation(int numberOfPoints, long seed) {

        Random random = new Random(seed);

        int pointsInsideTriangle = 0;

        for (int i = 0; i < numberOfPoints; i++) {

            double x = random.nextDouble() * 4.0;
            double y = random.nextDouble() * 4.0;

            if (isInsideTriangle(x, y)) {
                pointsInsideTriangle++;
            }
        }

        return SQUARE_AREA * ((double) pointsInsideTriangle / numberOfPoints);
    }

    /**
     * Runs 30 simulations using seeds:
     * seed, seed+1, ..., seed+29.
     */
    static SimulationResult runExperiment(int numberOfPoints, long initialSeed) {

        double areaSum = 0.0;
        double errorSum = 0.0;

        for (long seed = initialSeed;
             seed < initialSeed + 30;
             seed++) {

            double estimatedArea =
                    monteCarloSimulation(numberOfPoints, seed);

            areaSum += estimatedArea;
            errorSum += Math.abs(estimatedArea - EXACT_AREA);
        }

        return new SimulationResult(
                areaSum / 30.0,
                errorSum / 30.0
        );
    }

    public static void main(String[] args) {

        long initialSeed = 12345;

        int[] sampleSizes = {100, 1000, 10000, 100000};

        System.out.printf(
            "%-10s %-20s %-20s %-20s %-10s%n",
            "N",
            "Average Area",
            "Exact Area",
            "Average Error",
            "Seed"
        );

        for (int N : sampleSizes) {

            SimulationResult result =
                    runExperiment(N, initialSeed);

            System.out.printf(
                "%-10d %-20.8f %-20.8f %-20.8f %-10d%n",
                N,
                result.averageArea,
                EXACT_AREA,
                result.averageError,
                initialSeed
            );
        }
    }

    /**
     * Stores the results of the 30 simulations.
     */
    static class SimulationResult {

        double averageArea;
        double averageError;

        SimulationResult(double averageArea,
                         double averageError) {

            this.averageArea = averageArea;
            this.averageError = averageError;
        }
    }
}