import java.util.Scanner;
public class watt {
    public static void main(String[] args){
        Scanner haseeb = new Scanner(System.in);
        System.out.println("Enter the voltage (in vots):");
        float voltage = haseeb.nextFloat();
        System.out.println("Enter current (in ampere):");
        float current=haseeb.nextFloat();
        float power = voltage*current;
        System.out.println("Power consumption:" +power+"watts" );

    }
    
}
