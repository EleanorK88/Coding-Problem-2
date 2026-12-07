import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.math.*;

public class ItemGenerator
{
    public int weightMin, weightMax, valueMin, valueMax;
    public double corralation;
    public enum distribution{NORMAL, FLAT, RAND}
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
        Random rand = new Random(); //consider consolodating some code once public call is implemented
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

    public int[] generateNorm(int num, boolean weight)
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

        int std = r/6;
        int mean = r/2;
        for(int i = 0; i < num; i++)
        {
            int j = rand.nextInt(100);
            if(j < 68)
                vals[i] = rand.nextInt(std * 2) + (mean - std); //within 1 std
            else if(j <95)
                vals[i] = rand.nextInt(std * 4) + (mean - 2*std); //within 2
            else
                vals[i] = rand.nextInt(r) + offset; //full range
        }

        return vals;
    }

    public int[]generateFlat(int num, boolean weight)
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
            vals[i] = (int)(((rand.nextInt(r - 1) + offset) * rand.nextDouble()) + 1);
        }

        return vals;
    }

    public int[]generateCorrelation(int num, int[] weights)
    {
        int[] vals = new int[num];
        Random rand = new Random();
        int r = valueMax - valueMin;
        int offset = valueMin;

        if(corralation >= 0) //separate cases for positive and negative correlations
        {
            for(int i = 0; i < num; i++)
            {
                double j = rand.nextDouble();
                if(j < (1-corralation)) //chance of generating randomly, based on correlation
                    vals[i] = rand.nextInt(r) + offset;
                else //generate within a range of the existing value
                {
                    int min = Math.max(valueMin, weights[i] - (int)((double)r * (1 - corralation)));
                    int max = Math.min(valueMax, weights[i] + (int)((double)r * (1 - corralation)));
                    if(max == min)
                        max += 1;
                    vals[i] = rand.nextInt(max - min) + min;
                }
            }
        }
        else //negative correlation case
        {
            for(int i = 0; i < num; i++)
            {
                double j = rand.nextDouble();
                if(j < (1+corralation)) //chance of generating in full range based off correlation
                    vals[i] = rand.nextInt(r) + offset;
                else
                { //generate within range of the opposite of the existing value
                    int min = Math.max(valueMin, ((r + offset) - weights[i]) - (int)((double)r * (1 + corralation)));
                    int max = Math.min(valueMax, ((r + offset) - weights[i]) + (int)((double)r * (1 + corralation)));
                    if(max == min)
                        max += 1;
                    vals[i] = rand.nextInt(max - min) + min;
                }
            }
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
