public class Item implements Comparable<Item>
{
    private int weight, value;
    private double ratio;

    public Item(int w, int v)
    {
        weight = w;
        value = v;
        ratio = (double)v/(double)w;
    }

    public int getWeight(){return weight;}

    public int getValue(){return value;}

    public double getRatio(){return ratio;}

    public static Item[] makeItems(int[] weights, int[] vals)
    {
        Item[] list = new Item[Math.min(weights.length, vals.length)];

        for(int i = 0; i < Math.min(weights.length, vals.length); i++)
        {
            list[i] = new Item(weights[i], vals[i]);
        }

        return list;
    }

    @Override
    public int compareTo(Item other)
    {
        return Double.compare(this.ratio, other.ratio);
    }

    public String toString()
    {
        String s = "Item with " + weight + " weight and " + value + " value.";
        return s;
    }
}
