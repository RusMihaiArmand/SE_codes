package ex1_example;

import org.jgap.*;
import org.jgap.impl.*;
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
        int nrGenes = 12;
        IChromosome sampleChromosome = new Chromosome(conf,
                new BooleanGene(conf), nrGenes);
        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(20);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();
            System.out.println(
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " +
                            "individual: " + FitnessFunctionGrIV.Mapping((bestChrSoFar)));
        }
    }
}


//    public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello world!");
//    }
//}