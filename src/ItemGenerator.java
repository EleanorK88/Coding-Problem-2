import java.util.Random;
import java.math.*;

public class ItemGenerator
{
    public int weightMin, weightMax, valueMin, valueMax;
    public double corralation;
    public enum distribution{NORMAL, FLAT, LIN, RLIN, RAND}
    distribution weightDist;
    distribution valueDist;

    //no args
    public ItemGenerator()
    {
        weightMin = 1;
        weightMax = 50;
        valueMin = 1;
        valueMax = 50;
        corralation = 0;
        weightDist = distribution.RAND;
        valueDist = distribution.RAND;
    }

    //corralation and one distribution
    public ItemGenerator(int wMin, int wMax, int vMin, int vMax, double corr, distribution d)
    {
        weightMin = wMin; //needs input validation min < max
        weightMax = wMax;
        valueMin = vMin;
        valueMax = vMax;
        corralation = corr; //needs input validation -1 <= corr <= 1
        weightDist = d;
        valueDist = d;
    }

    //both distributions
    public ItemGenerator(int wMin, int wMax, int vMin, int vMax, distribution wD, distribution vD)
    {
        weightMin = wMin; //needs input validation min < max
        weightMax = wMax;
        valueMin = vMin;
        valueMax = vMax;
        corralation = 0; //needs input validation -1 <= corr <= 1
        weightDist = wD;
        valueDist = vD;
    }

    public int[] generateRand(int num, boolean weight) //make private later, call from public generate with logic
    {
        int[] vals = new int[num];
        Random rand = new Random();
        int r, offset;

        if(weight) //generate weights vs values, might change later
        {
            r = weightMax - weightMin;
            offset = weightMin;
        }
        else
        {
            r = valueMax - valueMin;
            offset = valueMin;
        }

        for(int i = 0; i < num; i++)
        {
            vals[i] = rand.nextInt(r) + offset;
        }

        return vals;
    }

    public String toString()
    {
        String s = "";
        if(this.corralation == 0)
            s = "Generating items with " + this.weightMin + " <= weight <= " + this.weightMax +
                    ", " + this.valueMin + " <= value <= " + valueMax +
                    ", a " + this.weightDist + " weight distribution, and a "
                    + this.valueDist + " value distribution.";
        else
            s = "Generating items with " + this.weightMin + " <= weight <= " + this.weightMax +
                    ", " + this.valueMin + " <= value <= " + valueMax +
                    ", a " + this.weightDist + " distribution, and a correlation of "
                    + this.corralation;

        return s;
    }
}
