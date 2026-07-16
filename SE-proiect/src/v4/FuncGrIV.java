package v4;

import org.jgap.*;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;
import v4.customErrors.InvalidInput;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;



public class FuncGrIV {
    private static final int MAX_ALLOWED_EVOLUTIONS = 30;
    public static void main(String[] args) throws
            InvalidConfigurationException, FileNotFoundException {

        int N, startPoint;

        Scanner scn = new Scanner(new File("src/v4/data.txt"));

        if(scn.hasNextInt()){
            N = scn.nextInt();
        }
        else
        {
            throw new InvalidInput("Missing value for N");
        }

        if(N < 0)
        {
            throw new InvalidInput("Invalid value for N");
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






        int M;
        if(scn.hasNextInt()){
            M = scn.nextInt();
        }
        else
        {
            throw new InvalidInput("Missing value for M");
        }

        if(M <= 0)
        {
            throw new InvalidInput("Invalid value for M");
        }


        Package[] packages = new Package[M];

        for (int i = 0; i < M; i++) {


            if (!scn.hasNextInt()) {
                throw new InvalidInput("Missing value for package location");
            }


            packages[i] = new Package();
            packages[i].setLocation(scn.nextInt());

            if(packages[i].getLocation()<0 || packages[i].getLocation()>N)
            {
                throw new InvalidInput("Package location out of bounds");
            }


            if (!scn.hasNextInt()) {
                throw new InvalidInput("Missing value for package destination");
            }

            packages[i].setDestination(scn.nextInt());

            if(packages[i].getDestination()<0 || packages[i].getDestination()>N)
            {
                throw new InvalidInput("Package destination out of bounds");
            }

            if(packages[i].getLocation() == packages[i].getDestination())
            {
                throw new InvalidInput("Package cannot be delivered to initial location");
            }

            packages[i].setStatus(0);


            if (!scn.hasNextInt()) {
                throw new InvalidInput("Missing value for package importance");
            }

            packages[i].setImportance(scn.nextInt());

            if(packages[i].getImportance()<=0)
            {
                throw new InvalidInput("Invalid value for package importance");
            }

        }





        Configuration conf = new DefaultConfiguration();
        Configuration.resetProperty(Configuration.PROPERTY_FITEVAL_INST);
        conf.setFitnessEvaluator(new DeltaFitnessEvaluator());
        conf.setPreservFittestIndividual(true);
        conf.setKeepPopulationSizeConstant(true);
        conf.setFitnessFunction(new FitnessFunctionTrajectory());


        FitnessFunctionTrajectory.setStartingPoint(startPoint);
        FitnessFunctionTrajectory.setRoads(roads);
        FitnessFunctionTrajectory.setPackages(packages);

        int nrGenes = 3*N;
        IChromosome sampleChromosome = new Chromosome(conf,
                new IntegerGene(conf,1,N), nrGenes);


        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(200);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();

            System.out.println(
                    "[ EVOLUTION #" + i +" ] " +
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " + "\n" +
                            "Path length: " + FitnessFunctionTrajectory.toStringPathLength(bestChrSoFar) + "\n" +
                            "Path: " + FitnessFunctionTrajectory.toStringPath(bestChrSoFar) + "\n" +
                            "Packages: " + FitnessFunctionTrajectory.toStringPackagesStatus(bestChrSoFar) +
                            "\n" + "\n" + "\n"
            );
        }



    }
}

