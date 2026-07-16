package v1;

import org.jgap.*;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;
import v1.customErrors.InvalidInput;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;



public class FuncGrIV {
    private static final int MAX_ALLOWED_EVOLUTIONS = 30;
    public static void main(String[] args) throws
            InvalidConfigurationException, FileNotFoundException {

        int N, startPoint;

        Scanner scn = new Scanner(new File("src/v1/data.txt"));

        if (scn.hasNextInt()) {
            N = scn.nextInt();
        }
        else
        {
            throw new InvalidInput("Missing value for N");
        }


        int[][] roads = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {


                if (!scn.hasNextInt()) {
                    throw new InvalidInput("Missing value for road length");
                }

                roads[i][j] = scn.nextInt();

                if(roads[i][j]<0)
                {
                    throw new InvalidInput("Road length cannot be negative");
                }
            }
        }



        if (!scn.hasNextInt()) {
            throw new InvalidInput("Missing value for starting point");
        }

        startPoint = scn.nextInt();

        if(startPoint<=0 || startPoint>N)
        {
            throw new InvalidInput("Starting point out of bounds");
        }





        Configuration conf = new DefaultConfiguration();
        Configuration.resetProperty(Configuration.PROPERTY_FITEVAL_INST);
        conf.setFitnessEvaluator(new DeltaFitnessEvaluator());
        conf.setPreservFittestIndividual(true);
        conf.setKeepPopulationSizeConstant(true);
        conf.setFitnessFunction(new FitnessFunctionTrajectory());


        FitnessFunctionTrajectory.setStartingPoint(startPoint);
        FitnessFunctionTrajectory.setRoads(roads);

        int nrGenes = N-1;
        IChromosome sampleChromosome = new Chromosome(conf,
                new IntegerGene(conf,1,N-1), nrGenes);


        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(200);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();

            System.out.println(
                    "[ " + i +" ] " +
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " + "\n" +
                            "lungime drum: " + FitnessFunctionTrajectory.toStringPathLength(bestChrSoFar) + "\n" +
                            "drum: " + FitnessFunctionTrajectory.toStringPath(bestChrSoFar) + "\n" + "\n" + "\n"
            );
        }



    }
}

