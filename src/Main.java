//run wide spanning tests, arbitrarily chosen cases I though would be interesting
public static void simpleTests()
{
    //test fully random (I.E. control)
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.RAND, ItemGenerator.distribution.RAND);
    Item[] itemsR1 = r1.generateItems(20);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("Control, Memoization: " + memoR1);
    System.out.println("Control, Greedy: " + greedyR1);
    System.out.println();

    //test high correlation
    ItemGenerator highCorr = new ItemGenerator(1, 50, 1, 50, .7, ItemGenerator.distribution.RAND);
    Item[] itemsHighCorr = highCorr.generateItems(20);
    Knapsack memoHighCorr = new Knapsack(150, itemsHighCorr);
    Knapsack greedyHighCorr = new Knapsack(150, itemsHighCorr);
    memoHighCorr.solve();
    greedyHighCorr.greedySolve();
    System.out.println("High Correlation, Memoization: " + memoHighCorr);
    System.out.println("High Correlation, Greedy: " + greedyHighCorr);
    System.out.println();

    //test low correlation
    ItemGenerator negCorr = new ItemGenerator(1, 50, 1, 50, -.7, ItemGenerator.distribution.RAND);
    Item[] itemsNegCorr = negCorr.generateItems(20);
    Knapsack memoNegCorr = new Knapsack(150, itemsNegCorr);
    Knapsack greedyNegCorr = new Knapsack(150, itemsNegCorr);
    memoNegCorr.solve();
    greedyNegCorr.greedySolve();
    System.out.println("Negative Correlation, Memoization: " + memoNegCorr);
    System.out.println("Negative Correlation, Greedy: " + greedyNegCorr);
    System.out.println();

    //test high capacity
    Item[] itemsR2 = r1.generateItems(50);
    Knapsack memoR2 = new Knapsack(500, itemsR2);
    Knapsack greedyR2 = new Knapsack(500, itemsR2);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("High capacity, Memoization: " + memoR2);
    System.out.println("High capacity, Greedy: " + greedyR2);
    System.out.println();

    //test normal
    ItemGenerator n1 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.NORMAL);
    Item[] itemsN1 = n1.generateItems(20);
    Knapsack memoN1 = new Knapsack(150, itemsN1);
    Knapsack greedyN1 = new Knapsack(150, itemsN1);
    memoN1.solve();
    greedyN1.greedySolve();
    System.out.println("Normal, Memoization: " + memoN1);
    System.out.println("Normal, Greedy: " + greedyN1);
    System.out.println();

    //test flat
    ItemGenerator f1 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.FLAT, ItemGenerator.distribution.FLAT);
    Item[] itemsF1 = f1.generateItems(20);
    Knapsack memoF1 = new Knapsack(150, itemsF1);
    Knapsack greedyF1 = new Knapsack(150, itemsF1);
    memoF1.solve();
    greedyF1.greedySolve();
    System.out.println("Flat, Memoization: " + memoF1);
    System.out.println("Flat, Greedy: " + greedyF1);
    System.out.println();
}

//run multiples tests on varied correlations, standardizing everything else
public static void correlationTests()
{
    //no correlation (I.E. control)
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR1 = r1.generateItems(20);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("Control, Memoization: " + memoR1);
    System.out.println("Control, Greedy: " + greedyR1);
    System.out.println();
    //Note: 0 correlation is functionally identical to two generating two independent lists with the same distribution

    //0.5 Correlation (weak positive)
    ItemGenerator r2 = new ItemGenerator(1, 50, 1, 50, .5, ItemGenerator.distribution.RAND);
    Item[] itemsR2 = r2.generateItems(20);
    Knapsack memoR2 = new Knapsack(150, itemsR2);
    Knapsack greedyR2 = new Knapsack(150, itemsR2);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("0.5 Correlation, Memoization: " + memoR2);
    System.out.println("0.5 Correlation, Greedy: " + greedyR2);
    System.out.println();

    //-0.5 Correlation (weak negative)
    ItemGenerator r3 = new ItemGenerator(1, 50, 1, 50, -.5, ItemGenerator.distribution.RAND);
    Item[] itemsR3 = r3.generateItems(20);
    Knapsack memoR3 = new Knapsack(150, itemsR3);
    Knapsack greedyR3 = new Knapsack(150, itemsR3);
    memoR3.solve();
    greedyR3.greedySolve();
    System.out.println("-0.5 Correlation, Memoization: " + memoR3);
    System.out.println("-0.5 Correlation, Greedy: " + greedyR3);
    System.out.println();

    //0.7 Correlation (medium positive)
    ItemGenerator r4 = new ItemGenerator(1, 50, 1, 50, 0.7, ItemGenerator.distribution.RAND);
    Item[] itemsR4 = r4.generateItems(20);
    Knapsack memoR4 = new Knapsack(150, itemsR4);
    Knapsack greedyR4 = new Knapsack(150, itemsR4);
    memoR4.solve();
    greedyR4.greedySolve();
    System.out.println("0.7 Correlation, Memoization: " + memoR4);
    System.out.println("0.7 Correlation, Greedy: " + greedyR4);
    System.out.println();

    //-0.7 Correlation (medium negative)
    ItemGenerator r5 = new ItemGenerator(1, 50, 1, 50, -.7, ItemGenerator.distribution.RAND);
    Item[] itemsR5 = r5.generateItems(20);
    Knapsack memoR5 = new Knapsack(150, itemsR5);
    Knapsack greedyR5 = new Knapsack(150, itemsR5);
    memoR5.solve();
    greedyR5.greedySolve();
    System.out.println("-0.7 Correlation, Memoization: " + memoR5);
    System.out.println("-0.7 Correlation, Greedy: " + greedyR5);
    System.out.println();

    //0.9 Correlation (strong positive)
    ItemGenerator r6 = new ItemGenerator(1, 50, 1, 50, 0.9, ItemGenerator.distribution.RAND);
    Item[] itemsR6 = r6.generateItems(20);
    Knapsack memoR6 = new Knapsack(150, itemsR1);
    Knapsack greedyR6 = new Knapsack(150, itemsR1);
    memoR6.solve();
    greedyR6.greedySolve();
    System.out.println("0.9 Correlation, Memoization: " + memoR6);
    System.out.println("0.9 Correlation, Greedy: " + greedyR6);
    System.out.println();

    //-0.9 Correlation (strong negative)
    ItemGenerator r7 = new ItemGenerator(1, 50, 1, 50, -.9, ItemGenerator.distribution.RAND);
    Item[] itemsR7 = r7.generateItems(20);
    Knapsack memoR7 = new Knapsack(150, itemsR7);
    Knapsack greedyR7 = new Knapsack(150, itemsR7);
    memoR7.solve();
    greedyR7.greedySolve();
    System.out.println("-0.9 Correlation, Memoization: " + memoR7);
    System.out.println("-0.9 Correlation, Greedy: " + greedyR7);
    System.out.println();
}

//run tests on all distribution combinations, standardizing everything else
public static void distributionTests()
{
    //both random (I. E., control)
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.RAND, ItemGenerator.distribution.RAND);
    Item[] itemsR1 = r1.generateItems(20);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("Random weights, random values, Memoization: " + memoR1);
    System.out.println("Random weights, random values, Greedy: " + greedyR1);
    System.out.println();

    //weight random, value normal
    ItemGenerator r2 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.RAND, ItemGenerator.distribution.NORMAL);
    Item[] itemsR2 = r2.generateItems(20);
    Knapsack memoR2 = new Knapsack(150, itemsR2);
    Knapsack greedyR2 = new Knapsack(150, itemsR2);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("Random weights, normal values, Memoization: " + memoR2);
    System.out.println("Random weights, normal values, Greedy: " + greedyR2);
    System.out.println();

    //weight random, value flat
    ItemGenerator r3 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.RAND, ItemGenerator.distribution.FLAT);
    Item[] itemsR3 = r3.generateItems(20);
    Knapsack memoR3 = new Knapsack(150, itemsR3);
    Knapsack greedyR3 = new Knapsack(150, itemsR3);
    memoR3.solve();
    greedyR3.greedySolve();
    System.out.println("Random weights, flat values, Memoization: " + memoR3);
    System.out.println("Random weights, flat values, Greedy: " + greedyR3);
    System.out.println();

    //weight normal, value random
    ItemGenerator r4 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.RAND);
    Item[] itemsR4 = r4.generateItems(20);
    Knapsack memoR4 = new Knapsack(150, itemsR4);
    Knapsack greedyR4 = new Knapsack(150, itemsR4);
    memoR4.solve();
    greedyR4.greedySolve();
    System.out.println("Normal weights, random values, Memoization: " + memoR4);
    System.out.println("Normal weights, random values, Greedy: " + greedyR4);
    System.out.println();

    //weight normal, value normal
    ItemGenerator r5 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.NORMAL);
    Item[] itemsR5 = r5.generateItems(20);
    Knapsack memoR5 = new Knapsack(150, itemsR5);
    Knapsack greedyR5 = new Knapsack(150, itemsR5);
    memoR5.solve();
    greedyR5.greedySolve();
    System.out.println("Normal weights, normal values, Memoization: " + memoR5);
    System.out.println("Normal weights, normal values, Greedy: " + greedyR5);
    System.out.println();

    //weight normal, value flat
    ItemGenerator r6 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.FLAT);
    Item[] itemsR6 = r6.generateItems(20);
    Knapsack memoR6 = new Knapsack(150, itemsR6);
    Knapsack greedyR6 = new Knapsack(150, itemsR6);
    memoR6.solve();
    greedyR6.greedySolve();
    System.out.println("Normal weights, flat values, Memoization: " + memoR6);
    System.out.println("Normal weights, flat values, Greedy: " + greedyR6);
    System.out.println();

    //weight flat, value random
    ItemGenerator r7 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.FLAT, ItemGenerator.distribution.RAND);
    Item[] itemsR7 = r7.generateItems(20);
    Knapsack memoR7 = new Knapsack(150, itemsR7);
    Knapsack greedyR7 = new Knapsack(150, itemsR7);
    memoR7.solve();
    greedyR7.greedySolve();
    System.out.println("Flat weights, random values, Memoization: " + memoR7);
    System.out.println("Flat weights, random values, Greedy: " + greedyR7);
    System.out.println();

    //weight flat, value normal
    ItemGenerator r8 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.FLAT, ItemGenerator.distribution.NORMAL);
    Item[] itemsR8 = r1.generateItems(20);
    Knapsack memoR8 = new Knapsack(150, itemsR8);
    Knapsack greedyR8 = new Knapsack(150, itemsR8);
    memoR8.solve();
    greedyR8.greedySolve();
    System.out.println("Flat weights, normal values, Memoization: " + memoR8);
    System.out.println("Flat weights, normal values, Greedy: " + greedyR8);
    System.out.println();

    //weight flat, value flat
    ItemGenerator r9 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.FLAT, ItemGenerator.distribution.FLAT);
    Item[] itemsR9 = r9.generateItems(20);
    Knapsack memoR9 = new Knapsack(150, itemsR9);
    Knapsack greedyR9 = new Knapsack(150, itemsR9);
    memoR9.solve();
    greedyR9.greedySolve();
    System.out.println("Flat weights, flat values, Memoization: " + memoR9);
    System.out.println("Flat weights, flat values, Greedy: " + greedyR9);
    System.out.println();
}

//run multiples tests on varied weight/value ranges, standardizing everything else
public static void rangeTests()
{
    //equal ranges (I.E. control)
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR1 = r1.generateItems(20);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("Equal ranges, Memoization: " + memoR1);
    System.out.println("Equal ranges, Greedy: " + greedyR1);
    System.out.println();

    //more varied weight
    ItemGenerator r2 = new ItemGenerator(1, 100, 1, 50, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR2 = r2.generateItems(20);
    Knapsack memoR2 = new Knapsack(150, itemsR2);
    Knapsack greedyR2 = new Knapsack(150, itemsR2);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("More varied weight, Memoization: " + memoR2);
    System.out.println("More varied weight, Greedy: " + greedyR2);
    System.out.println();

    //more varied value
    ItemGenerator r3 = new ItemGenerator(1, 50, 1, 100, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR3 = r3.generateItems(20);
    Knapsack memoR3 = new Knapsack(150, itemsR3);
    Knapsack greedyR3 = new Knapsack(150, itemsR3);
    memoR3.solve();
    greedyR3.greedySolve();
    System.out.println("More varied value, Memoization: " + memoR3);
    System.out.println("More varied value, Greedy: " + greedyR3);
    System.out.println();

    //Both more varied
    ItemGenerator r4 = new ItemGenerator(1, 100, 1, 100, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR4 = r4.generateItems(20);
    Knapsack memoR4 = new Knapsack(150, itemsR4);
    Knapsack greedyR4 = new Knapsack(150, itemsR4);
    memoR4.solve();
    greedyR4.greedySolve();
    System.out.println("Both varied, Memoization: " + memoR4);
    System.out.println("Both varied, Greedy: " + greedyR4);
    System.out.println();

    //Both more restricted
    ItemGenerator r5 = new ItemGenerator(1, 20, 1, 20, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR5 = r5.generateItems(20);
    Knapsack memoR5 = new Knapsack(150, itemsR5);
    Knapsack greedyR5 = new Knapsack(150, itemsR5);
    memoR5.solve();
    greedyR5.greedySolve();
    System.out.println("Both narrowed, Memoization: " + memoR5);
    System.out.println("Both narrowed, Greedy: " + greedyR5);
    System.out.println();
}

//run multiples tests on varied knapsack capacities, standardizing everything else
public static void capacityTests()
{
    //150 capacity (I.E. control)
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR1 = r1.generateItems(20);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("150 capacity, Memoization: " + memoR1);
    System.out.println("150 capacity, Greedy: " + greedyR1);
    System.out.println();
    //Note: using the same list of items since the only change is in the Knapsack capacity

    //50 capacity
    Knapsack memoR2 = new Knapsack(50, itemsR1);
    Knapsack greedyR2 = new Knapsack(50, itemsR1);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("50 capacity, Memoization: " + memoR2);
    System.out.println("50 capacity, Greedy: " + greedyR2);
    System.out.println();

    //300 capacity
    Knapsack memoR3 = new Knapsack(300, itemsR1);
    Knapsack greedyR3 = new Knapsack(300, itemsR1);
    memoR3.solve();
    greedyR3.greedySolve();
    System.out.println("300 capacity, Memoization: " + memoR3);
    System.out.println("300 capacity, Greedy: " + greedyR3);
    System.out.println();

    //500 capacity
    Knapsack memoR4 = new Knapsack(500, itemsR1);
    Knapsack greedyR4 = new Knapsack(500, itemsR1);
    memoR4.solve();
    greedyR4.greedySolve();
    System.out.println("500 capacity, Memoization: " + memoR4);
    System.out.println("500 capacity, Greedy: " + greedyR4);
    System.out.println();
}

//run multiples tests on varied number of input items, standardizing everything else
public static void numItemTests()
{
    //20 items (I.E. control)
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, 0, ItemGenerator.distribution.RAND);
    Item[] itemsR1 = r1.generateItems(20);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("20 items, Memoization: " + memoR1);
    System.out.println("20 items, Greedy: " + greedyR1);
    System.out.println();
    //Note: same ItemGenerator can be used, since generation parameters are constant

    //10 items
    Item[] itemsR2 = r1.generateItems(10);
    Knapsack memoR2 = new Knapsack(150, itemsR2);
    Knapsack greedyR2 = new Knapsack(150, itemsR2);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("10 items, Memoization: " + memoR2);
    System.out.println("10 items, Greedy: " + greedyR2);
    System.out.println();

    //15 items
    Item[] itemsR3 = r1.generateItems(15);
    Knapsack memoR3 = new Knapsack(150, itemsR3);
    Knapsack greedyR3 = new Knapsack(150, itemsR3);
    memoR3.solve();
    greedyR3.greedySolve();
    System.out.println("15 items, Memoization: " + memoR3);
    System.out.println("15 items, Greedy: " + greedyR3);
    System.out.println();

    //50 items
    Item[] itemsR4 = r1.generateItems(50);
    Knapsack memoR4 = new Knapsack(150, itemsR4);
    Knapsack greedyR4 = new Knapsack(150, itemsR4);
    memoR4.solve();
    greedyR4.greedySolve();
    System.out.println("50 items, Memoization: " + memoR4);
    System.out.println("50 items, Greedy: " + greedyR4);
    System.out.println();
}

//try to create consistently optimal and consistently suboptimal situations for greedy
//avoid 'cheating' like making the capacity high enough to fit all items
public static void testExtremes()
{
    //Ideal case for greedy
    ItemGenerator r1 = new ItemGenerator(1, 50, 1, 50, -.9, ItemGenerator.distribution.FLAT);
    Item[] itemsR1 = r1.generateItems(10);
    Knapsack memoR1 = new Knapsack(150, itemsR1);
    Knapsack greedyR1 = new Knapsack(150, itemsR1);
    memoR1.solve();
    greedyR1.greedySolve();
    System.out.println("Good case for greedy, Memoization: " + memoR1);
    System.out.println("Good case for greedy, Greedy: " + greedyR1);
    System.out.println();

    //Bad case for greedy
    ItemGenerator r2 = new ItemGenerator(1, 100, 1, 100, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.NORMAL);
    Item[] itemsR2 = r2.generateItems(50);
    Knapsack memoR2 = new Knapsack(250, itemsR2);
    Knapsack greedyR2 = new Knapsack(250, itemsR2);
    memoR2.solve();
    greedyR2.greedySolve();
    System.out.println("Bad case for greedy, Memoization: " + memoR2);
    System.out.println("Bad case for greedy, Greedy: " + greedyR2);
    System.out.println();
}

//helper method for verifying item generation
public static void printItemList(Item[] items)
{
    for (int i = 0; i < items.length; i++)
    {
        System.out.print(("(" + items[i].getWeight() + ", " + items[i].getValue() + ") "));
    }
}

void main()
{
    testExtremes();
}
