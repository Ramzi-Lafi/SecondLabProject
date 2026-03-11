public class EvenOrOdd {
    //Attributes
    int RandomNumber;
    int Remainder;

    public  void main(String[] args){
        //Generating the random number
        RandomNumber = (int)(Math.random() * 100) + 1;
        System.out.println("the random number of int type between 1 to 100 is: " + RandomNumber);

        //Chek if it is even or odd
        Remainder = RandomNumber % 2;
        if (Remainder == 0){
            System.out.println("The number " + RandomNumber +" is EVEN because its remainder when divided by 2 is 0");
        } else {
            System.out.println("The number " + RandomNumber +" is ODD because its remainder when divided by 2 is 1");
        }



    }
}
