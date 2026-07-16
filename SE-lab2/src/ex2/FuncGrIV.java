package ex2;

import ex2.FitnessFunctionGrIV;
import org.jgap.*;
import org.jgap.impl.BooleanGene;
import org.jgap.impl.DefaultConfiguration;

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
        conf.setFitnessFunction(new FitnessFunctionGrIV());
        int nrGenes = 66;
        IChromosome sampleChromosome = new Chromosome(conf,
                new BooleanGene(conf), nrGenes);
        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(200);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();

            System.out.println(
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " +
                            "individual: " +
                            Arrays.toString(FitnessFunctionGrIV.Mapping((bestChrSoFar))));
        }
    }
}


//    public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello world!");
//    }
//}