//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main()
{
    //IO.println(String.format("Hello and welcome!"));
    Item a = new Item(5, 6);
    //System.out.println(a.weight);
    //System.out.println(a.value);
    ItemGenerator test1 = new ItemGenerator();
    ItemGenerator test2 = new ItemGenerator(1,5,5,10, .5, ItemGenerator.distribution.NORMAL);
    ItemGenerator test3 = new ItemGenerator(1,5,5,10, ItemGenerator.distribution.RAND, ItemGenerator.distribution.LIN);
    System.out.println(test1);
    System.out.println(test2);
    System.out.println(test3);

    /*for (int i = 1; i <= 5; i++) {

        IO.println("i = " + i);
    }*/
}
