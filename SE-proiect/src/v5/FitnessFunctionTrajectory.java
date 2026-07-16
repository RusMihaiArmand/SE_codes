package v5;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;


public class FitnessFunctionTrajectory extends FitnessFunction {


    private static int startingPoint;
    private static int[][] roads;
    private static Package[] packagesData;

    public static Package[] getPackages() {
        return packagesData;
    }

    public static void setPackages(Package[] packages) {
        FitnessFunctionTrajectory.packagesData = packages;
    }


    public double evaluate(IChromosome chr) {
       int[] nodes = Mapping(chr);

       int currentPoint = startingPoint;

       int N = roads[0].length;
       int M = packagesData.length;

        Package[] packages = new Package[M];

        for(int pi = 0; pi < M; pi++) {
            packages[pi] = new Package(packagesData[pi].getLocation(),
                    packagesData[pi].getDestination(),packagesData[pi].getStatus(),
                    packagesData[pi].getImportance());
        }

       int i=0;
       double fitness = 0;

       int pathLength = 0;
       boolean finished = true;


       do {

           finished = true;

           for(int j=0; j<M; j++) {

               if(packages[j].getLocation()==currentPoint && packages[j].getStatus()==0) {
                   packages[j].setStatus(1);
               }

               if(packages[j].getDestination()==currentPoint && packages[j].getStatus()==1) {
                   packages[j].setStatus(2);
                   fitness += pathLength*5*packages[j].getImportance();
               }

               if(packages[j].getStatus()<2) {
                   finished = false;
               }

           }





            if(roads[currentPoint-1][nodes[i]-1] > 0)
                pathLength += roads[currentPoint-1][nodes[i]-1];
            else
                fitness += 100000;


            currentPoint = nodes[i];

           i++;


       } while( i< chr.size() && (!finished || (currentPoint!=startingPoint)));

        fitness += pathLength;
        fitness += i;


        for(int j=0; j<M; j++) {

            if(packages[j].getStatus()<2) {
                fitness += 10000*packages[j].getImportance();
            }

        }



        return fitness;
    }
    public static int[] Mapping(IChromosome chr) {

        int N = roads[0].length;
        int[] individ = new int[chr.size()];


        for(int k=0; k<chr.size();k++)
        {
            individ[k] = (int) chr.getGene(k).getAllele();
        }


        return individ;
    }






    public static String toStringPathLength(IChromosome chr)
    {
        String res = "Length = ";
        int[] nodes = Mapping(chr);

        int currentPoint = startingPoint;

        int N = roads[0].length;
        int M = packagesData.length;
        //       Package[] packages = packagesData;

        Package[] packages = new Package[M];

        for(int pi = 0; pi < M; pi++) {
            packages[pi] = new Package(packagesData[pi].getLocation(),
                    packagesData[pi].getDestination(),packagesData[pi].getStatus(),
                    packagesData[pi].getImportance());
        }
        int i=0;


        int pathLength = 0;
        boolean finished = true;

        do {

            finished = true;

            for(int j=0; j<M; j++) {

                if(packages[j].getLocation()==currentPoint && packages[j].getStatus()==0) {
                    packages[j].setStatus(1);
                }

                if(packages[j].getDestination()==currentPoint && packages[j].getStatus()==1) {
                    packages[j].setStatus(2);
                }

                if(packages[j].getStatus()<2) {
                    finished = false;
                }

            }


            if(roads[currentPoint-1][nodes[i]-1] > 0)
                pathLength += roads[currentPoint-1][nodes[i]-1];
            else
            {
                res += "INF";
                return res;
            }

            currentPoint = nodes[i];


            i++;
        } while( i< chr.size() && (!finished || currentPoint != startingPoint));








        if(finished)
        {
            res += pathLength;
        }
        else
        {
            res += "INF";
        }


        return res;
    }


    public static String toStringPath(IChromosome chr)
    {


        int[] nodes = Mapping(chr);

        int currentPoint = startingPoint;

        int N = roads[0].length;
        int M = packagesData.length;
        //       Package[] packages = packagesData;

        Package[] packages = new Package[M];

        for(int pi = 0; pi < M; pi++) {
            packages[pi] = new Package(packagesData[pi].getLocation(),
                    packagesData[pi].getDestination(),packagesData[pi].getStatus(),
                    packagesData[pi].getImportance());
        }

        int i=0;

        boolean finished = true;

        String res = "#" + startingPoint;

        do {

            finished = true;

            for(int j=0; j<M; j++) {

                if(packages[j].getLocation()==currentPoint && packages[j].getStatus()==0) {
                    packages[j].setStatus(1);
                }

                if(packages[j].getDestination()==currentPoint && packages[j].getStatus()==1) {
                    packages[j].setStatus(2);
                }

                if(packages[j].getStatus()<2) {
                    finished = false;
                }

            }



            //if(!finished) {
            res += " --> #" + nodes[i];
            //}


            currentPoint = nodes[i];



            i++;
        } while( i< chr.size() && ((!finished) || (currentPoint != startingPoint)));




        return res;
    }


    public static String toStringPackagesStatus(IChromosome chr)
    {


        int[] nodes = Mapping(chr);

        int currentPoint = startingPoint;

        int N = roads[0].length;
        int M = packagesData.length;

        Package[] packages = new Package[M];

        for(int pi = 0; pi < M; pi++) {
            packages[pi] = new Package(packagesData[pi].getLocation(),
                    packagesData[pi].getDestination(),packagesData[pi].getStatus(),
                    packagesData[pi].getImportance());
        }

        int i=0;

        boolean finished = true;

        String res = "";

        int picked = 0;
        int delivered = 0;

        do {

            finished = true;

            for(int j=0; j<M; j++) {

                if(packages[j].getLocation()==currentPoint && packages[j].getStatus()==0) {
                    packages[j].setStatus(1);
                    picked++;
                }

                if(packages[j].getDestination()==currentPoint && packages[j].getStatus()==1) {
                    packages[j].setStatus(2);
                    delivered++;
                }

                if(packages[j].getStatus()<2) {
                    finished = false;
                }

            }


            currentPoint = nodes[i];


            i++;
        } while( i< chr.size() && !finished);


        res += "Total packages: " + M;

        int percent = 100 * picked / M;
        res += "   Picked up : " + picked + " / " + M + " [ " + percent +" % ]";

        percent = 100 * delivered / M;
        res += "   Delivered : " + delivered + " / " + M + " [ " + percent +" % ]";


        double nothing = copyThing(chr);

        return res;
    }


    public static double copyThing(IChromosome chr)
    {
        int[] nodes = Mapping(chr);

        int currentPoint = startingPoint;

        int N = roads[0].length;
        int M = packagesData.length;
//       Package[] packages = packagesData;

        Package[] packages = new Package[M];

        for(int pi = 0; pi < M; pi++) {
            packages[pi] = new Package(packagesData[pi].getLocation(),
                    packagesData[pi].getDestination(),packagesData[pi].getStatus(),
                    packagesData[pi].getImportance());
        }

        int i=0;
        double fitness = 0;

        int pathLength = 0;
        int finalStep = -1;
        boolean finished = true;



        do {

            finished = true;

            for(int j=0; j<M; j++) {

                if(packages[j].getLocation()==currentPoint && packages[j].getStatus()==0) {
                    packages[j].setStatus(1);
                }

                if(packages[j].getDestination()==currentPoint && packages[j].getStatus()==1) {
                    packages[j].setStatus(2);
                    fitness += pathLength*5*packages[j].getImportance();
                }

                if(packages[j].getStatus()<2) {
                    finished = false;
                }

            }





            if(roads[currentPoint-1][nodes[i]-1] > 0)
                pathLength += roads[currentPoint-1][nodes[i]-1];
            else
                fitness += 100000;


            currentPoint = nodes[i];

            if(finished && currentPoint==startingPoint) {
                finalStep = i-1;
            }


            i++;
        } while( i< chr.size() && (!finished || (currentPoint!=startingPoint)));


        fitness += finalStep;

//        System.out.println(">>>final step: " + finalStep + "\n\n\n");


        for(int j=0; j<M; j++) {

            if(packages[j].getStatus()<2) {
                fitness += 10000*packages[j].getImportance();
            }

        }



        return fitness;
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