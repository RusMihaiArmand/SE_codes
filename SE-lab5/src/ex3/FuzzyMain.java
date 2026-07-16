package ex3;


import org.jgap.*;
import org.jgap.impl.BooleanGene;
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
		conf.setFitnessFunction(new FitnessFunctionFuzzy());

		
		Gene[] genes = new Gene[40];


		for (int i = 0; i < 20; i++) {
			genes[i] = new IntegerGene(conf, 1, 10);
		}

		for (int i = 20; i < 40; i++) {
			genes[i] = new BooleanGene(conf);
		}

		IChromosome sampleChromosome = new Chromosome(conf, genes);



//		int nrGenes = 20;
//		IChromosome sampleChromosome2 = new Chromosome(conf,
//				new IntegerGene(conf, 1, 10), nrGenes);

		conf.setSampleChromosome(sampleChromosome);
		conf.setPopulationSize(250);
		Genotype population = Genotype.randomInitialGenotype(conf);
		for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
			population.evolve();
			IChromosome bestChrSoFar = population.getFittestChromosome();
			System.out.println(i + ". " +
					"Fitness: " + bestChrSoFar.getFitnessValue() + "\n" +
					"individual: " + new FitnessFunctionFuzzy().MappingAsString(bestChrSoFar)
			+ "\n\n\n");
		}
	}
} 

