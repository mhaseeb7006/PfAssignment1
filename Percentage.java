import java.util.Scanner;
public class Percentage{
    public static void main(String[] args){
        Scanner haseeb = new Scanner (System.in);
        System.out.print("Enter obtained marks:");
        float om;
        om=haseeb.nextFloat();
        System.out.print("Enter maximum marks:");
        float mm;
        mm=haseeb.nextFloat();
        float Percentage = (om/mm)*100;
        System.out.print("Percentage marks:"+ Percentage +"%");




    }

}