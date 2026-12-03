import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Knapsack
{
    private int capacity, usedCap, takenVal;
    private boolean filled;
    private LinkedList<Item> takenItems;
    public Item[] sortedItems;

    public Knapsack(int wMax)
    {
        capacity = wMax;
        filled = false;
        takenItems = new LinkedList<>();
    }

    public void solve(Item[] items)
    {

    }

    public void greedySolve(Item[] items)
    {
        Arrays.sort(items, Collections.reverseOrder()); //presort list by value/weight ratio
        sortedItems = items;

        for(int i = 0; i < items.length; i++)
        {
            if(items[i].getWeight() < capacity - usedCap)
            {
                takenItems.add(items[i]);
                usedCap += items[i].getWeight();
                takenVal += items[i].getValue();
                System.out.println("took " + items[i]);
            }
        }
        filled = true;
    }

    public String getTaken()
    {
        return takenItems.toString();
    }

    public String toString()
    {
        String s = "";
        if(!filled)
            s = "The Knapsack is empty, it has a capacity of " + capacity;
        else
            s = "The Knapsack has " + takenItems.size() + " items, with a total weight of " + usedCap +
                    " and holds a value of " + takenVal;

        return s;
    }
}
