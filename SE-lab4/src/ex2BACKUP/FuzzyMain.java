package ex2BACKUP;

import org.jgap.*;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;


public class FuzzyMain {
	private static final int MAX_ALLOWED_EVOLUTIONS = 300;
	public static void main(String[] args) throws
	InvalidConfigurationException{
		Configuration conf = new DefaultConfiguration();
		Configuration.resetProperty(Configuration.PROPERTY_FITEVAL_INST);
		//low value for fitness = better
		conf.setFitnessEvaluator(new DeltaFitnessEvaluator());
		conf.setPreservFittestIndividual(true);
		conf.setKeepPopulationSizeConstant(true);
		conf.setFitnessFunction(new FLETPNFitnessFunction());
		// int nrGenes = 10;
		int nrGenes = 108;
		IChromosome sampleChromosome = new Chromosome(conf,
				new IntegerGene(conf, 0, 5), nrGenes);
		conf.setSampleChromosome(sampleChromosome);
		conf.setPopulationSize(50);
		Genotype population = Genotype.randomInitialGenotype(conf);
		for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
			population.evolve();
			IChromosome bestChrSoFar = population.getFittestChromosome();
			System.out.println(i + ". " +
					"Fitness: " + bestChrSoFar.getFitnessValue() + ", " +
					"individual: " + new FLETPNFitnessFunction().MappingAsString(bestChrSoFar,0,108));
		}
	}
} 

