package ex2;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;

import core.TableParser;
import core.FuzzyPetriLogic.FuzzyDriver;
import core.FuzzyPetriLogic.FuzzyToken;
import core.FuzzyPetriLogic.Tables.*;

public class FLETPNFitnessFunction extends FitnessFunction {

	private static final double[] yrefValues = { -1, -0.5, 0, 0.5, 1, -999};
	private static final int optimizationHorizon = 20;
//	public double evaluate(IChromosome chr) {
//		OneXTwoTable FLRS = Mapping(chr);
//		double errorSum = 0;
//		//should use every possible setpoint
//		for (double yref : yrefValues){
//			double[] y = GetY(FLRS, yref);
//			for (int i=0; i < optimizationHorizon; i++)
//				errorSum += Math.abs(y[i]-yref);
//		}
//		return errorSum;
//	}


	public double evaluate(IChromosome chr) {
		TwoXOneTable FLRS1 = Mapping1(chr);
		TwoXTwoTable FLRS2 = Mapping2(chr);
		double errorSum = 0;

		//should use every possible combination of inputs
		for (double x1 : yrefValues)
			for (double x2 : yrefValues)
				for (double d : yrefValues){
//					FuzzyToken[] yref = GetYRef(x1, x2, d);
					double[] yref = GetYRef(x1, x2, d);


//					FuzzyToken[] y = GetY(FLRS1, FLRS2, x1, x2, d);
					double[] y = GetY(FLRS1, FLRS2, x1, x2, d);


//					errorSum += GetDiff(yref[0],y[0]) + GetDiff(yref[1],y[1]);
					errorSum += Math.abs(yref[0]-y[0]) + Math.abs(yref[1]-y[1]);
				}

		return errorSum;
	}

	double[] GetYRef(double x1, double x2, double d) {

		double[] result = new double[2];

		if(x1 == -999 || x2 == -999)
		{
			result[0] = -999;
			result[1] = -999;
		}

		if(d==-999)
			d=0;


		if( x1-x2 > d)
		{
			result[0] = 1;
			result[1] = -999;
		}
		else
		{
			if( x2-x1 > d)
			{
				result[0] = -999;
				result[1] = -1;
			}
			else
			{
				result[0] = 1;
				result[1] = -1;
			}
		}

		return result;
	}



	double[] GetY(TwoXOneTable FLRS1, TwoXTwoTable FLRS2, double x1, double x2, double d) {
		FuzzyDriver driver = FuzzyDriver.createDriverFromMinMax(-1, 1);

		FuzzyToken x1Fuzzy = driver.fuzzifie(x1);
		FuzzyToken x2Fuzzy = driver.fuzzifie(x2);

		FuzzyToken p4 = FLRS1.execute(new FuzzyToken[] {x1Fuzzy, x2Fuzzy})[0];

		FuzzyToken dFuzzy = driver.fuzzifie(d);

		FuzzyToken[] y = FLRS2.execute(new FuzzyToken[] {p4, dFuzzy});


		double y1;
		if(driver.defuzzify(y[0]) == null)
			y1 = -999;
		else
			y1 = driver.defuzzify(y[0]);

		double y2;
		if(driver.defuzzify(y[1]) == null)
			y2 = -999;
		else
			y2 = driver.defuzzify(y[1]);


		return new double[] { y1, y2  };
	}


	public TwoXOneTable Mapping1(IChromosome chr) {
		TableParser parser = new TableParser();
		String tableAsString = MappingAsString1(chr);


		return parser.parseTwoXOneTable(tableAsString);
	}


	public TwoXTwoTable Mapping2(IChromosome chr) {
		TableParser parser = new TableParser();
		String tableAsString = MappingAsString2(chr);

		return parser.parseTwoXTwoTable(tableAsString);
	}


	public String MappingAsString1(IChromosome chr) {
		// construim tabelul ca string: {[<ZR,ZR><NM,PL><NL,NL><NL,PM><NL,NM>]}
		String tableAsString = "";
		tableAsString += "{[";


		for(int i = 0; i<5; i++)
		{
			for(int j = 0; j <5; j++)
			{
				int gene_i = ((Integer)chr.getGene(i*6 + j).getAllele()).intValue();

				tableAsString += "<" + getFuzzyValueAsString(gene_i) + ">";

			}
		}

		tableAsString += "]}";

		System.out.println(tableAsString);

		return tableAsString;
	}

	public String MappingAsString2(IChromosome chr) {
		// construim tabelul ca string: {[<ZR,ZR><NM,PL><NL,NL><NL,PM><NL,NM>]}
		String tableAsString = "";
		tableAsString += "{[";


		for(int i = 0; i<5; i++)
		{
			for(int j = 0; j <5; j++)
			{
				int gene_i = ((Integer)chr.getGene(36 + (i*6 + j)*2 ).getAllele()).intValue();
				int gene_j = ((Integer)chr.getGene(36 + (i*6 + j)*2 + 1 ).getAllele()).intValue();

				tableAsString += "<" + getFuzzyValueAsString(gene_i) + "," + getFuzzyValueAsString(gene_j)+ ">";

			}
		}

		tableAsString += "]}";

		System.out.println(tableAsString);

		return tableAsString;
	}


	public String MappingAsString(IChromosome chr, int startPos, int endPos) {
		// construim tabelul ca string: {[<ZR,ZR><NM,PL><NL,NL><NL,PM><NL,NM>]}
		String tableAsString = "";
		tableAsString += "{[";
		for (int i=startPos;i<endPos;i=i+2) {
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
			case 5: return "FF";
			default: return "";
		}
	}

} 

