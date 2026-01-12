import java.util.Scanner;
public class Triangle {
    public static void main(String[] args){
        Scanner haseeb = new Scanner(System.in);

        System.out.println("Enter side a");
        double a = haseeb.nextDouble();
        System.out.println("Enter side b");
        double b = haseeb.nextDouble();
        System.out.println("Enter side c");
        double c = haseeb.nextDouble();
        double s = (a+b+c)/2;
        double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println("area of triangle is:"+area);
    }
    
}
