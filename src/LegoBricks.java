public class LegoBricks {
//Attributes
    int AmountOfBricks;
    int ContainerCapacity;
    int FullContainers;
    int TotalContainers;
    int RemainingBricks;

    public  void main(String[] args){
        //Generating Random number of bricks (odd)
        AmountOfBricks = (int)(Math.random()* 51 ) + 50;
        if (AmountOfBricks % 2 == 0) AmountOfBricks--;
        System.out.println("the number of bricks we have is: " + AmountOfBricks + " bricks");

        //Generating Random number of capacity of container (even)
        ContainerCapacity = (int)(Math.random()* 6 ) + 5;
        if (ContainerCapacity %2 == 1) ContainerCapacity++;
        System.out.println("the capacity of our conatainers is: "+ ContainerCapacity +" bricks");

        //calculate how many full containers we have
        FullContainers = AmountOfBricks / ContainerCapacity;
        System.out.println("we have: " + FullContainers + " full container");

        //Calculate the remainder of bricks
        RemainingBricks = AmountOfBricks % ContainerCapacity;

        //Calculate Total of containers
        if (RemainingBricks > 0 ) TotalContainers = FullContainers + 1;
         else TotalContainers =FullContainers;
        System.out.println("our total of conatainer is: " + TotalContainers + " bricks");

        //printing the remaining bricks
        System.out.println("the number of the bricks in the container that is not full is: " + RemainingBricks + " bricks");




    }
}
