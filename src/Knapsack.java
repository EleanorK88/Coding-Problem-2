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

    //constructor method
    public Knapsack(int wMax, Item[] input)
    {
        capacity = wMax;
        filled = false;
        takenItems = new LinkedList<>();
        items = input;
    }

    //solve Knapsack problem using memoization. object parameters are updated with solution.
    public void solve()
    {
        memoList = new int[items.length + 1][capacity + 1];
        for(int i = 0; i <= items.length; i++) //fill each square in matrix
        {
            for(int j = 0; j <= capacity; j++)
                fillCell(i, j);
        }
        filled = true;

        //backtrack through matrix to find items taken and total weight
        findTaken(items.length, capacity);
    }

    //helper method - fill a single cell of the subproblem solution matrix
    private void fillCell(int index, int capacity)
    {
        if(index == 0 || capacity == 0) //base cases
            memoList[index][capacity] = 0;
        else
        {
            if(items[index - 1].getWeight() <= capacity) //check if the item can be taken
            { //fill cell with max available value
                memoList[index][capacity] =
                        Math.max(items[index - 1].getValue() + memoList[index - 1][capacity-items[index - 1].getWeight()],
                                memoList[index - 1][capacity]);
            } //NOTE: memoList is 1 indexed, items is 0 indexed, yes this sucks.
            else //leave the item if it is too heavy
                memoList[index][capacity] = memoList[index - 1][capacity];
        }
    }

    //helper method - backtrack through solutions matrix to find items taken
    private void findTaken(int i, int cap)
    {
        if(i == 0 || cap == 0) //base case
            return;

        if(memoList[i][cap] == memoList[i-1][cap])
            findTaken(i-1, cap); //just recursive call if item was not taken
        else
        { //if item was taken, update object parameters and make recursive call
            takenItems.add(items[i-1]);
            takenVal += items[i-1].getValue(); //should match memoList[items.length][capacity]
            usedCap += items[i-1].getWeight();
            findTaken(i-1, cap - items[i-1].getWeight());
        }
    }

    //solve Knapsack problem with greedy algorithm, take highest value/weight ratio item that fits
    public void greedySolve()
    {
        Arrays.sort(items, Collections.reverseOrder()); //presort list by value/weight ratio

        for(int i = 0; i < items.length; i++)
        {
            if(items[i].getWeight() < capacity - usedCap) //ignore items that are too heavy
            {
                takenItems.add(items[i]); //add item, increase weight and value taken
                usedCap += items[i].getWeight();
                takenVal += items[i].getValue();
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
