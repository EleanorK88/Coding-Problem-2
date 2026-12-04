import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Knapsack
{
    private int capacity, usedCap, takenVal;
    private boolean filled;
    private LinkedList<Item> takenItems;
    private int[][] memoList;
    private Item[] items;

    public Knapsack(int wMax, Item[] input)
    {
        capacity = wMax;
        filled = false;
        takenItems = new LinkedList<>();
        items = input;
    }

    public void solve()
    {
        memoList = new int[items.length + 1][capacity + 1];
        for(int i = 0; i <= items.length; i++)
        {
            for(int j = 0; j <= capacity; j++)
                fillCell(i, j);
        }
        filled = true;
        //System.out.println("Value: " + memoList[items.length][capacity]);
        findTaken(items.length, capacity);
    }

    private void fillCell(int index, int capacity)
    {
        if(index == 0 || capacity == 0)
        {
            memoList[index][capacity] = 0;
        }
        else
        {
            if(items[index - 1].getWeight() <= capacity)
            { //NOTE: memolist is 1 indexed, items is 0 indexed, yes this sucks.
                memoList[index][capacity] =
                        Math.max(items[index - 1].getValue() + memoList[index-1][capacity-items[index - 1].getWeight()],
                                memoList[index-1][capacity]);
            }
            else
                memoList[index][capacity] = memoList[index - 1][capacity];
        }
    }

    private void findTaken(int i, int cap)
    {
        if(i == 0 || cap == 0)
            return;

        if(memoList[i][cap] == memoList[i-1][cap])
            findTaken(i-1, cap);
        else
        {
            takenItems.add(items[i-1]);
            takenVal += items[i-1].getValue(); //technically not needed, using to verify reconstruction
            usedCap += items[i-1].getWeight();
            findTaken(i-1, cap - items[i-1].getWeight());
        }
    }

    public void greedySolve()
    {
        Arrays.sort(items, Collections.reverseOrder()); //presort list by value/weight ratio

        for(int i = 0; i < items.length; i++)
        {
            if(items[i].getWeight() < capacity - usedCap)
            {
                takenItems.add(items[i]);
                usedCap += items[i].getWeight();
                takenVal += items[i].getValue();
                //System.out.println("took " + items[i]);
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
