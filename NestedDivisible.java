import java.util.Scanner;

public class NestedDivisible{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        int num = scan.nextInt();
        
        if(num % 3 == 0){
            if(num % 5 == 0){
                System.out.println("The number is divisible by 3 and 5");
            }
            else{
                System.out.println("The number is divisible by 3");
            }
        }
        else{
            if(num % 5 == 0){
                System.out.println("The number is divisible by 5");
            }
            else{
                System.out.println("The number is not divisible by 3 and 5");
            }
        }
        }
}