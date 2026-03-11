public class MarsWeightRamzi {
    //Attributes
    float EarthWeightRamzi;
    float MarsGravityRamzi;
    float MarsWeightRamzi;
    double MarsWeightDoubleRamzi;
    int MarsWeightIntRamzi;
    char MarsWeightCharRamzi;
    int FinalResultRamzi;

    public  void main(String[] args){
        //Float Part
        EarthWeightRamzi = 70f;
        MarsGravityRamzi = 0.38f;
        MarsWeightRamzi = EarthWeightRamzi * MarsGravityRamzi;
        System.out.printf("The float type of Mars Weight of Ramzi is: %f \n", MarsWeightRamzi);

        //Double Part
        MarsWeightDoubleRamzi = MarsWeightRamzi;
        System.out.printf("the double Type of Mars weight of Ramzi is : %.4f \n", MarsWeightDoubleRamzi);

        //Integer Part
        MarsWeightIntRamzi = (int) MarsWeightDoubleRamzi;
        System.out.printf("the integer Type of Mars weight of Ramzi is : %d \n", MarsWeightIntRamzi);

        //Char Part
        MarsWeightCharRamzi = (char) MarsWeightIntRamzi;
        System.out.printf("the char Type of Mars weight of Ramzi is : %c \n", MarsWeightCharRamzi);

        //The final result
        FinalResultRamzi = MarsWeightCharRamzi + 777;
        System.out.printf("the final result of Mars weight of Ramzi is : %d \n", FinalResultRamzi);

    }
}