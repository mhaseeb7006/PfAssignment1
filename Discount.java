import java.util.Scanner;
public class Discount {
    public static void main(String[] args){
        Scanner haseeb = new Scanner(System.in);

        System.out.println("Enter original selling price:");
        float originalsellingprice = haseeb.nextFloat();
        System.out.println("Enter  discount perc:");
        float discountperc = haseeb.nextFloat();
        float discountamount = (discountperc/100)*originalsellingprice;
        float discountprice = originalsellingprice - discountamount;
        System.out.println("Discounted selling price is :" + discountprice);



    }
    
}
