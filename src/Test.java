void main(){
    Scanner input = new Scanner(System.in);
    System.out.println("Select Opration from menu:\n1- sum (addition)\n2- multiply\n3- subtract\n4- divide\n5- remainder ");
    System.out.println("enter 1st number: ");
    int numS1 = input.nextInt();
    System.out.println("enter 2ed number: ");
    int numS2 = input.nextInt();
    System.out.println(numS1 + " + " + numS2 + " = " + (numS1 + numS2));

    System.out.println(numS1 + " x " + numS2 + " = " + (numS1 * numS2));

    System.out.println(numS1 + " - " + numS2 + " = " + (numS1 - numS2));

    System.out.println(numS1 + " / " + numS2 + " = " + (numS1 / numS2));

    System.out.println(numS1 + " % " + numS2 + " = " + (numS1 % numS2));


    System.out.println();
    System.out.println("======================================");
    System.out.println();
}
