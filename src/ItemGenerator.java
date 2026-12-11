import java.util.Random;
import java.math.*;

public class ItemGenerator
{
    public int weightMin, weightMax, valueMin, valueMax;
    public double corralation;
    public enum distribution{NORMAL, FLAT, RAND}
    distribution weightDist;
    distribution valueDist;

    //no args constructor, arbitrary defaults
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

    //constructor specifying corralation and one distribution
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

    //constructor specifying both distributions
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

    //generate a list of items based of the object parameters, one argument: number of items to generate
    public Item[] generateItems(int num)
    {
        Item[] items;

        int[] w; //generate weights based on distribution
        if(weightDist == distribution.RAND)
            w = generateRand(num, weightMax-weightMin, weightMin);
        else if(weightDist == distribution.NORMAL)
            w = generateNorm(num, weightMax-weightMin, weightMin);
        else
            w = generateFlat(num, weightMax-weightMin, weightMin);
        int v[];

        if(Math.abs(corralation) < 0.001) //with no correlation - generate values from distribution
        {
            if(valueDist == distribution.RAND)
                v = generateRand(num, valueMax-valueMin, valueMin);
            else if(valueDist == distribution.NORMAL)
                v = generateNorm(num, valueMax-valueMin, valueMin);
            else
                v = generateFlat(num, valueMax-valueMin, valueMin);
        }
        else //use correlation if it is specified
        {
            v = generateCorrelation(num, w);
        }
        items = Item.makeItems(w, v);

        return items;
    }

    //helpr method - generate items completely randomly
    private int[] generateRand(int num, int r, int offset) //make private later, call from public generate with logic
    {
        int[] vals = new int[num];
        Random rand = new Random();

        for(int i = 0; i < num; i++)
            vals[i] = rand.nextInt(r) + offset;

        return vals;
    }

    //helper method - generate items with normal distribution
    private int[] generateNorm(int num, int r, int offset)
    {
        int[] vals = new int[num];
        Random rand = new Random();

        int std = r/6;
        int mean = r/2;

        //Note: weighted very heavily since values can always be within 1 STD
        for(int i = 0; i < num; i++)
        {
            int j = rand.nextInt(100);
            if(j < 68) //68% chance to be within 1 STD
                vals[i] = rand.nextInt(std * 2) + (mean - std);
            else if(j <95) //95% chance to be within 2 STD
                vals[i] = rand.nextInt(std * 4) + (mean - 2*std);
            else //5% chance to be anywhere in range
                vals[i] = rand.nextInt(r) + offset;
        }

        return vals;
    }

    //helper method - generate items weighted towards bottom of range
    private int[]generateFlat(int num, int r, int offset)
    {
        int[] vals = new int[num];
        Random rand = new Random();

        for(int i = 0; i < num; i++) //multiply by a random double, use offset to not go below minimum
        {
            double val = rand.nextInt(r); //generate the value
            val *= rand.nextDouble(); //reduce it by a random double
            val = (int)val + offset; //add the minimum

            vals[i] = (int)val;
        }

        return vals;
    }

    //helper method = generate values based of weights and correlations
    private int[]generateCorrelation(int num, int[] weights)
    {
        int[] vals = new int[num];
        Random rand = new Random();
        int r = valueMax - valueMin;
        int offset = valueMin;
        int wr = weightMax - weightMin;

        if(corralation >= 0) //separate cases for positive and negative correlations
        {
            for(int i = 0; i < num; i++)
            {
                double j = rand.nextDouble();
                if(j < (1-corralation)) //chance of generating completely randomly, based on correlation
                    vals[i] = rand.nextInt(r) + offset;
                else //generate within a range of the existing value
                {
                    int scaledVal = (int)(((double)r * ((double)(weights[i] - weightMin)/wr)) + .01) + valueMin; //get matching value in value range

                    int min = Math.max(valueMin, (scaledVal) - (int)((double)r * (1 - corralation)));
                    int max = Math.min(valueMax, (scaledVal) + (int)((double)r * (1 - corralation)));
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
                    int scaledVal = (int)(((double)r * ((double)(weights[i] - weightMin)/wr)) + .01) + valueMin;

                    int min = Math.max(valueMin, ((r + offset) - scaledVal) - (int)((double)r * (1 + corralation)));
                    int max = Math.min(valueMax, ((r + offset) - scaledVal) + (int)((double)r * (1 + corralation)));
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
