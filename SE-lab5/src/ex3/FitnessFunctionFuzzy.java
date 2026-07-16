package ex3;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;

public class FitnessFunctionFuzzy extends FitnessFunction {


	int N=10;
	double[] Vi = {8.0,10.0,7.5,12.0,9.0,11.0,6.5,13.0,7.0,5.5};
//	double[] Di = {12,14,9,18,10,15,8,20,11,7};
	double[] x = {1.2,0.8,2.4,3.2,4.1,6.5,8.0,9.3,10.0,7.8,14.5,16.0,18.2,19.5,17.0,-3.0,-4.2,-6.5,-8.0,-9.3};
	double[] y = {2.5,3.1,1.7,3.4,2.0,1.0,2.2,0.7,3.5,4.0,12.0,14.0,13.1,15.0,11.2,1.5,-2.0,0.8,-1.5,2.7};

//	double[] Ci = {4, 5, 3, 8, 4, 7, 2, 10, 4, 2};
	double[] mi = {1.2,0.8,1.5,2.0,1.0,2.5,3.0,1.8,2.7,3.5,4.0,5.0,3.8,4.5,3.2,1.5,2.2,3.0,2.8,4.7};


	double[] Ci = {9, 5, 13, 8, 8, 7, 2, 15, 4, 2};
	double[] Di = {17,14,9,28,12,15,8,26,11,17};

	public double evaluate(IChromosome chr) {

		double fitness = 0;


		double[][] positions = new double[N][2];
		double[] batteryLife = new double[N];
		double[] capacityLeft = new double[N];
		double[] timeUsed = new double[N];


		for(int i = 0; i < N; i++) {
			for(int j = 0; j < 2; j++) {
				positions[i][j] = 0;
			}
			batteryLife[i] = Di[i];
			capacityLeft[i] = Ci[i];
			timeUsed[i] = 0;
		}

		int[] drones = Mapping(chr);


		for(int i=0; i<x.length; i++)
		{


			double distance = Math.sqrt(
					Math.abs(x[i]-positions[drones[i]][0])*Math.abs(x[i]-positions[drones[i]][0]) +
							Math.abs(y[i]-positions[drones[i]][1])*Math.abs(y[i]-positions[drones[i]][1]));




			positions[drones[i]][0] = x[i];
			positions[drones[i]][1] = y[i];

			batteryLife[drones[i]] -= distance;
			capacityLeft[drones[i]] -= mi[i];

			timeUsed[drones[i]] += distance/Vi[drones[i]];


			boolean finished = true;

			for(int j=i+1; j<x.length; j++)
			{
				if(drones[j]==drones[i])
					finished = false;
			}

			if(!finished && drones[i+20]==1)
			{
				distance = Math.sqrt(
						Math.abs(0-positions[drones[i]][0])*Math.abs(0-positions[drones[i]][0]) +
								Math.abs(0-positions[drones[i]][1])*Math.abs(0-positions[drones[i]][1]));

				batteryLife[drones[i]] -= distance;

				positions[drones[i]][0] = 0;
				positions[drones[i]][1] = 0;

				timeUsed[drones[i]] += distance/Vi[drones[i]];

				batteryLife[drones[i]] = Di[drones[i]];
				timeUsed[drones[i]] += 20;
			}

			if(batteryLife[drones[i]]<0)
				fitness += 1000 * Math.abs(batteryLife[drones[i]]);
		}


		double maxTime = 0;
		for(int i=0; i<N; i++)
		{
			if(timeUsed[i]>maxTime)
				maxTime = timeUsed[i];

			if(capacityLeft[i]<0)
				fitness += 1000 * (-capacityLeft[i]);
		}

		fitness += maxTime;


		return fitness;
	} 
	

	
	public int[] Mapping(IChromosome chr) {

		int[] drones = new int[x.length * 2];

		for (int i=0;i<x.length;i++) {
			drones[i] = ((Integer)chr.getGene(i).getAllele()).intValue()-1;
		}

		for(int i=x.length; i<x.length*2;i++) {

			if(((Boolean) chr.getGene(i).getAllele()).booleanValue())
				drones[i] = 1;
			else
				drones[i] = 0;
		}


		return drones;

	}
	
	public String MappingAsString(IChromosome chr) {

		String res = "";






		double[][] positions = new double[N][2];
		double[] batteryLife = new double[N];
		double[] capacityLeft = new double[N];
		double[] timeUsed = new double[N];

		for(int i = 0; i < N; i++) {
			for(int j = 0; j < 2; j++) {
				positions[i][j] = 0;
			}
			batteryLife[i] = Di[i];
			capacityLeft[i] = Ci[i];
			timeUsed[i] = 0;
		}

		int[] drones = Mapping(chr);

		for (int i=0;i<x.length;i++) {
			res += "#" + (drones[i]+1) + "  ";

			if(drones[i+20]==1)
				res += "CHARGE  ; ";
			else
				res += "; ";
		}

		res += "\n";

		for(int i=0; i<x.length; i++)
		{
			double distance = Math.sqrt(
					Math.abs(x[i]-positions[drones[i]][0])*Math.abs(x[i]-positions[drones[i]][0]) +
							Math.abs(y[i]-positions[drones[i]][1])*Math.abs(y[i]-positions[drones[i]][1]));


			positions[drones[i]][0] = x[i];
			positions[drones[i]][1] = y[i];

			batteryLife[drones[i]] -= distance;

			capacityLeft[drones[i]] -= mi[i];
			timeUsed[drones[i]] += distance/Vi[drones[i]];

		}


		double maxTime = 0;
		for(int i=0; i<N; i++)
		{
			if(timeUsed[i]>maxTime)
				maxTime = timeUsed[i];
		}

		res += "BATTERY LEFT: ";
		for (int i=0;i<N;i++) {
			res += batteryLife[i] + "  ; ";
		}
		res += " \n ";


		res += "CAPACITY LEFT: ";
		for (int i=0;i<N;i++) {
			res += capacityLeft[i] + "  ; ";
		}
		res += " \n ";

		res += "Time: " + maxTime;

		return res;
	}
	


} 

