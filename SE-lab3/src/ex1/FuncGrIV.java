package ex1;

import org.jgap.*;
import org.jgap.impl.BooleanGene;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.DoubleGene;

import java.util.Arrays;

public class FuncGrIV {
    private static final int MAX_ALLOWED_EVOLUTIONS = 30;
    public static void main(String[] args) throws
            InvalidConfigurationException{
        Configuration conf = new DefaultConfiguration();
        Configuration.resetProperty(Configuration.PROPERTY_FITEVAL_INST);
//low value for fitness = better
        conf.setFitnessEvaluator(new DeltaFitnessEvaluator());
        conf.setPreservFittestIndividual(true);
        conf.setKeepPopulationSizeConstant(true);
        conf.setFitnessFunction(new FitnessFunctionTrajectory());
//        int nrGenes = 11*14;
//        IChromosome sampleChromosome = new Chromosome(conf,
//                new BooleanGene(conf), nrGenes);

        int nrGenes = 13;
        IChromosome sampleChromosome = new Chromosome(conf,
                new DoubleGene(conf,-2,2), nrGenes);


        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(200);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();

            System.out.println(
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " +
                            "u: " + FitnessFunctionTrajectory.toStringU(bestChrSoFar) +
                            "y: " + FitnessFunctionTrajectory.toStringY(bestChrSoFar) +
                            "error: " + FitnessFunctionTrajectory.toStringError(bestChrSoFar)


            );
        }
    }
}

