package ex1;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;

import core.TableParser;
import core.FuzzyPetriLogic.FuzzyDriver;
import core.FuzzyPetriLogic.FuzzyToken;
import core.FuzzyPetriLogic.Tables.OneXTwoTable;

public class FitnessFunctionFuzzy extends FitnessFunction {
	private static final double[] yrefValues = { -1, -0.5, 0, 0.5, 1};
	private static final int optimizationHorizon = 20;
	public double evaluate(IChromosome chr) {
		OneXTwoTable FLRS = Mapping(chr);
		double errorSum = 0;
		//should use every possible setpoint
		for (double yref : yrefValues){
			double[] y = GetY(FLRS, yref);
			for (int i=0; i < optimizationHorizon; i++)
				errorSum += Math.abs(y[i]-yref);
		}
		return errorSum;
	} 
	
	double[] GetY(OneXTwoTable FLRS, double yref) {
		FuzzyDriver driver = FuzzyDriver.createDriverFromMinMax(-1, 1);
		double y = yref;
		double[] result_y = new double[optimizationHorizon];
		double x1 = 1, x2 = 0;
		for (int t=0;t<optimizationHorizon;t++) {
			double e = y - yref;
			FuzzyToken E = driver.fuzzifie(e);
			FuzzyToken[] U = FLRS.execute(new FuzzyToken[] {E});
			FuzzyToken U1 = U[0];
			FuzzyToken U2 = U[1];
			double u1 = driver.defuzzify(U1);
			double u2 = driver.defuzzify(U2);
			
			//simulez plant:
			double x1_aux = 0.2*x1 - 0.4*x2+u2;
			double x2_aux = -0.1*x1 + 0.9*x2 -0.1*u1 - 0.1*u2;
			y = x2;
			x1 = x1_aux;
			x2 = x2_aux;
			
			result_y[t] = y;
		}
		return result_y;
	}
	
	public OneXTwoTable Mapping(IChromosome chr) {
		TableParser parser = new TableParser();
		String tableAsString = MappingAsString(chr);
		return parser.parseOneXTwoTable(tableAsString);
	}
	
	public String MappingAsString(IChromosome chr) {
		// construim tabelul ca string: {[<ZR,ZR><NM,PL><NL,NL><NL,PM><NL,NM>]}
		String tableAsString = "";
		tableAsString += "{[";
		for (int i=0;i<10;i=i+2) {
			int gene_i = ((Integer)chr.getGene(i).getAllele()).intValue();
			int gene_ip1 = ((Integer)chr.getGene(i+1).getAllele()).intValue();
			
			tableAsString += "<" + getFuzzyValueAsString(gene_i) + "," 
						+ getFuzzyValueAsString(gene_ip1) + ">";
		}
		tableAsString += "]}";
		return tableAsString;
	}
	
	String getFuzzyValueAsString(int nr) {
		switch (nr) {
			case 0: return "NL";
			case 1: return "NM";
			case 2: return "ZR";
			case 3: return "PM";
			case 4: return "PL";
			default: return "";
		}
	}

} 

