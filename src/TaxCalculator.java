import java.math.BigDecimal;

public class TaxCalculator {
    //Attributes
    double NetPriceDouble;
    double GrossPriceDouble;
    double TotalGrossDouble;
    double FinalNetDouble;

    public  void main(String[] args){

        //////////////////using double//////////////////////

        NetPriceDouble = 9.99;
        System.out.println("the net price of our product is: " + NetPriceDouble);

        System.out.println("\n----------the results using double type -------------------------\n");

        //calculating the gross
        GrossPriceDouble = 9.99 * 1.23;
        System.out.println("the gross price of our product using double type is: " + GrossPriceDouble);

        //calculating the total
        TotalGrossDouble = GrossPriceDouble * 10000;
        System.out.println("the total price of our product using double type is: " + TotalGrossDouble);

        //calculating the total excluding VAT
        FinalNetDouble = TotalGrossDouble / 1.23;
        System.out.println("the total price of our product excluding VAT using double type is: " + FinalNetDouble);

        /////////////using bigdicimal/////////////

        System.out.println("\n----------the results using BigDecimal class -------------------------\n");

        BigDecimal netBD = new BigDecimal("9.99");
        BigDecimal VATBD = new BigDecimal("1.23");

        //calculating the gross
        BigDecimal grossBD = netBD.multiply(VATBD);
        System.out.println("the gross price of our product using BigDecimal class is: " + grossBD);

        //calculating the total
        BigDecimal TotalGrossBD = grossBD.multiply(new BigDecimal(10000));
        System.out.println("the total price of our product using BigDecimal class is: " + TotalGrossBD);

        //calculating the total excluding VAT
        BigDecimal FinalNetBD = TotalGrossBD.divide(VATBD);
        System.out.println("the total price of our product excluding VAT using BigDecimal class is: " + FinalNetBD);

        System.out.println("\n----------The Conclusion -------------------------\n");
        //the conclusion
        System.out.println("BigDecimal is more accurate compared to double when it comes to calculating Money");
    }
}
