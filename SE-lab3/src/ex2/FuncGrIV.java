package ex2;

import org.jgap.*;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.DoubleGene;

public class FuncGrIV {
    private static final int MAX_ALLOWED_EVOLUTIONS = 30;
    public static void main(String[] args) throws
            InvalidConfigurationException{
        Configuration conf = new DefaultConfiguration();
        Configuration.resetProperty(Configuration.PROPERTY_FITEVAL_INST);
        conf.setFitnessEvaluator(new DeltaFitnessEvaluator());
        conf.setPreservFittestIndividual(true);
        conf.setKeepPopulationSizeConstant(true);
        conf.setFitnessFunction(new FitnessFunctionTrajectory());

        int nrGenes = 11;
        IChromosome sampleChromosome = new Chromosome(conf,
                new DoubleGene(conf,-10,10), nrGenes);


        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(200);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();

            System.out.println(
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " + "\n" +
                            "valori: " + FitnessFunctionTrajectory.toStringVals(bestChrSoFar) + "\n" +
                            "y masurat: " + FitnessFunctionTrajectory.toStringYmas() + "\n" +
                            "y proces: " + FitnessFunctionTrajectory.toStringYproces(bestChrSoFar) + "\n" +
                            "error: " + FitnessFunctionTrajectory.toStringError(bestChrSoFar) + "\n" + "\n" + "\n"
            );
        }
    }
}

