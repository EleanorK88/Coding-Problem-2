public class Item implements Comparable<Item>
{
    private int weight, value;
    private double ratio;

    //constructor method
    public Item(int w, int v)
    {
        weight = w;
        value = v;
        if(w == 0) //handle divide by 0
            ratio = (double)v/((double)w + .001);
        else
            ratio = (double)v/(double)w;
    }

    public int getWeight(){return weight;}

    public int getValue(){return value;}

    public double getRatio(){return ratio;}

    //combine lists of weights and values into a list of items for Knapsack
    public static Item[] makeItems(int[] weights, int[] vals)
    {
        Item[] list = new Item[Math.min(weights.length, vals.length)];

        for(int i = 0; i < Math.min(weights.length, vals.length); i++)
        {
            list[i] = new Item(weights[i], vals[i]);
        }

        return list;
    }

    //needed so Items can be sorted for greedySolve
    @Override
    public int compareTo(Item other)
    {
        return Double.compare(this.ratio, other.ratio);
    }

    public String toString()
    {
        String s = "Item with " + weight + " weight and " + value + " value";
        return s;
    }
}
