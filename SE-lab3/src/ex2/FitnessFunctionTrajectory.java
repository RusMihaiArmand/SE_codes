package ex2;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;


public class FitnessFunctionTrajectory extends FitnessFunction {

    private static final double[] uInt = { 0, 0, 2, 2, 1, 1, 1.5, 2, 2,
            1, 1, 1, 0, 0 };


    public double evaluate(IChromosome chr) {
        double[] valori = Mapping(chr);
        double[] yMas = GetYmasurat(uInt);
        double[] yProces = GetYprocess(valori);

        double errorSum = 0;
        for (int i=0; i<yMas.length; i++)
            errorSum += Math.abs(yProces[i]-yMas[i]);

        return errorSum;
    }
    public static double[] Mapping(IChromosome chr) {
        double[] individ = new double[11];

        for(int k=0; k<=10;k++)
        {

            individ[k] = (double) chr.getGene(k).getAllele();

        }


        return individ;
    }

    public static double[] GetYprocess(double[] valori) {

        double[] a = {valori[0], valori[1], valori[2], valori[3]};
        double[] b = {valori[4], valori[5]};
        double[] c = {valori[6], valori[7]};
        double d = valori[8];


        double[][] x = new double[uInt.length+1][2];
        double[] y = new double[uInt.length];

        x[0][0] = valori[9];
        x[0][1] = valori[10];

        for (int i=0; i<uInt.length; i++)
        {
            y[i] = c[0] * x[i][0] + c[1] * x[i][1]  + d * uInt[i];

            x[i+1][0] = a[0] * x[i][0] + a[1] * x[i][1]   + b[0] *  uInt[i];
            x[i+1][1] = a[2] * x[i][0] + a[3] * x[i][1]   + b[1] *  uInt[i];
        }


        return y;
    }

    public static double[] GetYmasurat(double[] u) {
        double[] y = new double[u.length];

        for (int i=0; i<u.length; i++)
        {
            y[i] = Math.sqrt(u[i]);
        }

        return y;
    }



    public static String toStringYmas()
    {
        double[] y = GetYmasurat(uInt);
        String res = "";

        for (double v : y) {
            res = res + v + " ";
        }


        return res;
    }


    public static String toStringYproces(IChromosome chr)
    {
        double[] valori = Mapping(chr);
        double[] y = GetYprocess(valori);
        String res = "";

        for(int k=0; k< y.length;k++) {
            res = res + y[k] + " ";

        }


        return res;
    }


    public static String toStringVals(IChromosome chr)
    {
        double[] valori = Mapping(chr);

        String res = "a = [ " + valori[0] + " ; " + valori[1] + " ; " + valori[2] + " ; " + valori[3] + " ] " +
                " b = [ " + valori[4] + " ; " + valori[5] + " ] " +
                " c = [ " + valori[6] + " ; " + valori[7] + " ] " +
                " d = " + valori[8] +  " " +
                " x0 = [ " + valori[9] + " ; " + valori[10] + " ]" ;


        return res;
    }


    public static String toStringError(IChromosome chr)
    {

        double[] valori = Mapping(chr);
        double[] yMas = GetYmasurat(uInt);
        double[] yProc = GetYprocess(valori);

        String res = "";

        for(int k=0; k < yProc.length;k++) {
            double error =  yMas[k] - yProc[k];
            res = res + error + " ";
        }

        res += "; ";

        return res;
    }

}