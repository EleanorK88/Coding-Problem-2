//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main()
{
    ItemGenerator test1 = new ItemGenerator(1, 50, 1, 30, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.NORMAL);
    ItemGenerator test2 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.NORMAL, ItemGenerator.distribution.RAND);
    ItemGenerator test3 = new ItemGenerator(1, 50, 1, 50, ItemGenerator.distribution.RAND, ItemGenerator.distribution.NORMAL);
    ItemGenerator test4 = new ItemGenerator(1, 50, 1, 50, -.7, ItemGenerator.distribution.NORMAL);
    ItemGenerator test5 = new ItemGenerator(1, 50, 1, 50, .7, ItemGenerator.distribution.FLAT);
    Item[] items1 = test1.generateItems(50);
    Item[] items2 = test2.generateItems(50);
    Item[] items3 = test3.generateItems(50);
    Item[] items4 = test4.generateItems(50);
    Item[] items5 = test5.generateItems(50);

    for(int i = 0; i < 50; i++)
        System.out.print("(" + items1[i].getWeight() + "," + items1[i].getValue() + ") ");
    System.out.println();
    for(int i = 0; i < 50; i++)
        System.out.print("(" + items2[i].getWeight() + "," + items2[i].getValue() + ") ");
    System.out.println();
    for(int i = 0; i < 50; i++)
        System.out.print("(" + items3[i].getWeight() + "," + items3[i].getValue() + ") ");
    System.out.println();
    for(int i = 0; i < 50; i++)
        System.out.print("(" + items4[i].getWeight() + "," + items4[i].getValue() + ") ");
    System.out.println();
    for(int i = 0; i < 50; i++)
        System.out.print("(" + items5[i].getWeight() + "," + items5[i].getValue() + ") ");
    System.out.println();

}
