import java.util.Random;
public class MonteCarloLakeArea {

    // Área do quadrado que contém o triângulo
    static final double SQUARE_AREA = 16.0;

    // Área exata do triângulo equilátero
    static final double EXACT_AREA = Math.sqrt(3);

    // Vértices do triângulo
    static final double[] A = {0.0, 0.0};
    static final double[] B = {2.0, 0.0};
    static final double[] C = {1.0, Math.sqrt(3)};

    /**
     * Recebe um ponto e dois vértices do triângulo e calcula
     * o sinal da equação da reta por meio do produto vetorial.
     * O sinal indica em qual lado da reta o ponto está localizado.
     */
    static double lineEquation(double[] p, double[] a, double[] b) {

    double A = a[1] - b[1];
    double B = b[0] - a[0];
    double C = a[0] * b[1] - b[0] * a[1];

    return A * p[0] + B * p[1] + C;
}
    /**
     * Verifica se um ponto está localizado no interior
     * do triângulo utilizando o sinal das três retas
     * que formam seus lados.
     */
    static boolean isInsideTriangle(double x, double y) {

    double[] p = {x, y};

    double d1 = lineEquation(p, A, B);
    double d2 = lineEquation(p, B, C);
    double d3 = lineEquation(p, C, A);

    boolean hasNegative = d1 < 0 || d2 < 0 || d3 < 0;
    boolean hasPositive = d1 > 0 || d2 > 0 || d3 > 0;

    return !(hasNegative && hasPositive);
}

    /**
     * Executa uma única simulação de Monte Carlo para estimar
     * a área do triângulo.
     *
     * Gera N pontos aleatórios dentro do quadrado,
     * conta quantos pertencem ao triângulo e utiliza
     * essa proporção para estimar sua área.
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
     * Executa 30 simulações independentes utilizando
     * sementes consecutivas (seed, seed+1, ..., seed+29)
     * e calcula a média das áreas estimadas e dos erros.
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

    /**
     * Executa uma única simulação de Monte Carlo,
     * calcula o erro absoluto em relação à área exata
     * e imprime os resultados formatados.
     */
    static void printSingleSimulationResult(int numberOfPoints, long seed) {

        double estimatedArea = monteCarloSimulation(numberOfPoints, seed);
        double absoluteError = Math.abs(estimatedArea - EXACT_AREA);

        System.out.printf(
            "%-10d %-20.8f %-20.8f %-20.8f %-10d%n",
            numberOfPoints,
            estimatedArea,
            EXACT_AREA,
            absoluteError,
            seed
        );
    }

    public static void main(String[] args) {

        //matrícula Augusto Henrique 083476
        long initialSeed = 17; 

        // Quantidade de pontos utilizada em cada experimento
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

        System.out.println("Single Monte Carlo Simulation");
        System.out.printf(
            "%-10s %-20s %-20s %-20s %-10s%n",
            "N",
            "Estimated Area",
            "Exact Area",
            "Absolute Error",
            "Seed"
        );

        int[] singleSamples = {100, 1000, 10000, 100000};

        for (int N : singleSamples) {
            printSingleSimulationResult(N, initialSeed);
        }

    }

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