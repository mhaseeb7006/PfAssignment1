import java.util.Scanner;
public class originalprice {
    public static void main(String[] args){
        Scanner haseeb = new Scanner(System.in);
        System.out.println("Enter discounted selling price :");
        float discountprice=haseeb.nextFloat();
        System.out.println("Enter the discounted percentage:");
        float discountedperc = haseeb.nextFloat();
        float originalsellingprice = discountprice/(1-discountedperc/100);
        System.out.println("original selling price is:" + originalsellingprice);
    }
    
}
