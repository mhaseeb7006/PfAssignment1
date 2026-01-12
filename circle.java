import java.util.Scanner;
public class circle {
    public static void main(String[] args){
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the radius of circle:");
        float radius;
        radius = read.nextFloat();
        float circumference = 2*3.14159f*radius;
        float area = 3.14159f*radius*radius;
        System.out.println("Circumference of circle is :" + circumference);
        System.out.println("area of circle is :"+ area);

    }
    
}
