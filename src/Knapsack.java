public class Knapsack
{
    private int capacity, usedCap, takenVal;
    private boolean filled;
    private Item[] takenItems;

    public Knapsack(int wMax)
    {
        capacity = wMax;
        filled = false;
    }

    public void solve(Item[] items)
    {

    }

    public void greedySolve(Item[] items)
    {

    }

    public String toString()
    {
        String s = "";
        if(!filled)
            s = "The Knapsack is empty, it has a capacity of " + capacity;
        else
            s = "The Knapsack has " + takenItems.length + " items, with a total weight of " + usedCap +
                    " and holds a value of " + takenVal;

        return s;
    }
}
