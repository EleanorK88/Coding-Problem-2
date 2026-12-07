//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main()
{
    /*Item a = new Item(5, 6);
    System.out.println(a.weight);
    System.out.println(a.value);
    ItemGenerator test1 = new ItemGenerator();
    ItemGenerator test2 = new ItemGenerator(1,5,5,10, .5, ItemGenerator.distribution.NORMAL);
    ItemGenerator test3 = new ItemGenerator(1,5,5,10, ItemGenerator.distribution.RAND, ItemGenerator.distribution.LIN);
    System.out.println(test1);
    System.out.println(test2);
    System.out.println(test3);*/

    /*int[] w = new int[15];
    int[] v = new int[15];
    ItemGenerator gener = new ItemGenerator();
    w = gener.generateRand(15, true);
    v = gener.generateRand(15, false);
    Item[] input = Item.makeItems(w, v);
    Knapsack test = new Knapsack(150);
    System.out.println(test);
    test.greedySolve(input);
    System.out.println(test);
    for(int i = 0; i < test.sortedItems.length; i++)
    {
        System.out.print(test.sortedItems[i] + " ");
    }
    System.out.println(test.getTaken()); */

    /*int[] w;
    int[] v;
    ItemGenerator gener = new ItemGenerator();
    w = gener.generateRand(15, true);
    v = gener.generateRand(15, false);
    Item[] input = Item.makeItems(w, v);
    Knapsack test1 = new Knapsack(150, input);
    test1.solve();
    System.out.println(test1);
    System.out.println(test1.getTaken());
    Knapsack test2 = new Knapsack(150, input);
    test2.greedySolve();
    System.out.println(test2);
    System.out.println(test2.getTaken());*/

    /*int[] a;
    int[] b;
    ItemGenerator gener = new ItemGenerator();
    a = gener.generateFlat(200, true);
    b = gener.generateFlat(200, false);
    for(int i = 0; i < 200; i++)
        System.out.print(a[i] + " ");
    System.out.println();
    for(int i = 0; i < 200; i++)
        System.out.print(b[i] + " ");*/

    /*ItemGenerator gener = new ItemGenerator(1, 50, 1, 50, -0.7, ItemGenerator.distribution.NORMAL);
    int[] w = gener.generateRand(100, true);
    int[] v = gener.generateCorrelation(100, w);
    for(int i = 0; i < 100; i++)
        System.out.print("(" + w[i] + "," + v[i] + ") ");*/
}
