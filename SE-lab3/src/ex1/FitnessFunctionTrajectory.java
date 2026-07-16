package ex1;

import org.jgap.*;


public class FitnessFunctionTrajectory extends FitnessFunction {

    private static final double[] yref = { 0, 0, 2, 2, 1, 1, 1.5, 2, 2,
            1, 1, 1, 0, 0 };

    private static final int optimizationHorizon = 13;

    public double evaluate(IChromosome chr) {
        double[] u = Mapping(chr);
        double[] y = GetY(u);
        double errorSum = 0;
        for (int i=0; i<optimizationHorizon; i++)
            errorSum += Math.abs(y[i]-yref[i]);
        return errorSum;
    }
    public static double[] Mapping(IChromosome chr) {
        double[] individ = new double[13];

        for(int k=0; k<=12;k++)
        {
//            double base10 = 0;
//            for (int i = 0; i < 11; i++) {
//                boolean allele =
//                        ((Boolean) chr.getGene(k*11 + i).getAllele()).booleanValue();
//                if (allele)
//                    base10 += Math.pow(2, i);
//            }
//
//            individ[k] = base10 / (Math.pow(2, 11) - 1) * 4 - 2;

            individ[k] = (double) chr.getGene(k).getAllele();

        }


        return individ;
    }

    public static double[] GetY(double[] u) {
        double[] y = new double[u.length+1];
        double[][] x = new double[u.length+1][2];

        x[0][0] = 0;
        x[0][1] = 0;

        for (int i=0; i<u.length; i++)
        {
            x[i+1][0] = 0.8 * x[i][0] + 0.1 * x[i][1]   + 5 *  u[i];
            x[i+1][1] = 0.2 * x[i][0] + 0.7 * x[i][1]   + 3 *  u[i];
        }



        for (int i=0; i<x.length; i++)
        {
            y[i] = 0.3 * x[i][0] - 0.7 * x[i][1];
        }

        return y;
    }

    public static String toStringU(IChromosome chr)
    {
        String res = "";

        for(int k=0; k<=12;k++) {
            res = res + chr.getGene(k).getAllele() + " ";

        }

        res += "; ";

        return res;
    }


    public static String toStringY(IChromosome chr)
    {

        double[] u =Mapping(chr);
        double[] y = GetY(u);

        String res = "";

        for(int k=0; k< y.length;k++) {
            res = res + y[k] + " ";
        }

        res += "; ";

        return res;
    }

    public static String toStringError(IChromosome chr)
    {

        double[] u =Mapping(chr);
        double[] y = GetY(u);

        String res = "";

        for(int k=0; k < y.length;k++) {
            double error =  yref[k] - y[k];
            res = res + error + " ";
        }

        res += "; ";

        return res;
    }
}