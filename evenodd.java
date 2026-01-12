import java.util.Scanner;
public class evenodd {
    public static void main(String[] args){
        Scanner haseeb = new Scanner(System.in);
        System.out.println("Enter an integer");
        int num = haseeb.nextInt();
        if (num %2==0) {
            System.out.println("it is an even number");
            
        }
        else{
            System.out.println("it is an odd number");
        }

    }
    
}
