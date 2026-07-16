package ex2;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;

public class FitnessFunctionGrIV extends FitnessFunction {
    private final double POSITIVE_BIAS = 5;

    public double calculateP(double a0, double a1, double a2, double a3,
                             double a4, double a5, double val)
    {

        return a5*Math.pow(val,5) + a4*Math.pow(val,4) + a3*Math.pow(val,3) +
                a2*Math.pow(val,2) + a1*val + a0;
    }


    public double evaluate(IChromosome chr) {
        double[] individ = Mapping(chr);


        double fitness = 0;

        for(int k=0; k<=1000; k++)
        {
            fitness += Math.abs(
                    calculateP(individ[0],individ[1],individ[2],
                            individ[3],individ[4],individ[5],k*Math.PI/1000)

                            - Math.sin(k*Math.PI/1000)
            );

        }

//        double fitness = Math.pow(individ, 4) - 2 * Math.pow(individ, 2) -
//                individ;
        return fitness + POSITIVE_BIAS;
    }


    public static double[] Mapping(IChromosome chr) {

        double[] individ = new double[6];
        for(int k=0; k<=5;k++)
        {
            double base10 = 0;
            for (int i = 0; i < 11; i++) {
                boolean allele =
                        ((Boolean) chr.getGene(k*11 + i).getAllele()).booleanValue();
                if (allele)
                    base10 += Math.pow(2, i);
            }

            individ[k] = base10 / (Math.pow(2, 11) - 1) * 20 - 10;

        }


        return individ;
    }
}

