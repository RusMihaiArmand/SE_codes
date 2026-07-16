package v2;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;




public class FitnessFunctionTrajectory extends FitnessFunction {

    private static final double[] uInt = { 0, 0, 2, 2, 1, 1, 1.5, 2, 2,
            1, 1, 1, 0, 0 };

    private static int startingPoint;
    private static int[][] roads;


    public double evaluate(IChromosome chr) {
       int[] nodes = Mapping(chr);


        double fitness = 0;

        if(roads[startingPoint-1][nodes[0]-1] > 0)
            fitness +=  roads[startingPoint-1][nodes[0]-1];
        else
            fitness += 10000;

        for (int i=1; i<nodes.length; i++)
        {
            if(roads[nodes[i-1]-1][nodes[i]-1] > 0)
                fitness +=  roads[nodes[i-1]-1][nodes[i]-1];
            else
                fitness += 10000;
        }


        int N = roads[0].length;

        if(roads[nodes[nodes.length-1]-1][startingPoint-1] > 0)
            fitness +=  roads[nodes[nodes.length-1]-1][startingPoint-1];
        else
            fitness += 10000;


        boolean[] uniqueNodes = new boolean[N];
        uniqueNodes[startingPoint-1]=true;


        for (int i=0; i<nodes.length; i++)
        {
            if(uniqueNodes[nodes[i]-1])
                fitness += 10000;
            else
                uniqueNodes[nodes[i]-1] = true;
        }


        return fitness;
    }
    public static int[] Mapping(IChromosome chr) {

        int N = roads[0].length;
        int[] individ = new int[N-1];

        for(int k=0; k<N-1;k++)
        {

            individ[k] = (int) chr.getGene(k).getAllele();

            if(individ[k]>=startingPoint)
                individ[k]++;

        }


        return individ;
    }






    public static String toStringPathLength(IChromosome chr)
    {
        String res = "Length = ";
        int[] nodes = Mapping(chr);
        int l = 0;

        if(roads[startingPoint-1][nodes[0]-1] > 0)
            l +=  roads[startingPoint-1][nodes[0]-1];
        else
        {
            res += "INF";
            return res;
        }

        for (int i=1; i<nodes.length; i++)
        {
            if(roads[nodes[i-1]-1][nodes[i]-1] > 0)
                l +=  roads[nodes[i-1]-1][nodes[i]-1];
            else
            {
                res += "INF";
                return res;
            }
        }



        if(roads[nodes[nodes.length-1]-1][startingPoint-1] > 0)
            l +=  roads[nodes[nodes.length-1]-1][startingPoint-1];
        else
        {
            res += "INF";
            return res;
        }


        res += l;
        return res;
    }


    public static String toStringPath(IChromosome chr)
    {
        int[] nodes = Mapping(chr);

        String res = "#" + startingPoint;

        for(int i=0; i<nodes.length; i++)
        {
            res += " --> #" + nodes[i];
        }

        res += " --> #" + startingPoint;

        return res;
    }




    public static int getStartingPoint() {
        return startingPoint;
    }

    public static void setStartingPoint(int s) {
        startingPoint = s;
    }

    public static int[][] getRoads() {
        return roads;
    }

    public static void setRoads(int[][] p) {
        roads = p;
    }
}