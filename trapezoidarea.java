import java.util.Scanner;
public class trapezoidarea {
    public static void main(String[] args){
        Scanner haseeb = new Scanner(System.in);
        System.out.println("Enter lenth of first parallel side (a)");
        float a = haseeb.nextFloat();
        System.out.println("Enter length of second parallel side (b)");
        float b = haseeb.nextFloat();
        System.out.println("Enter perpendicular distance(h)");
        float h =haseeb.nextFloat();
        float area = h*(a+b)/2;
        System.out.println("area of trapezoid is :" +area);
    }
    
}
