import java.util.Scanner;

public class ScholarshipEligibility{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the GPA : ");
        float GPA = scan.nextFloat();
        
        System.out.println("Enter the Attention : ");
        int attention = scan.nextInt();
        
        System.out.println("Enter the Attitude : ");
        int attitude = scan.nextInt();
        
        if(GPA > 3.2){
            if(attention > 80){
                if(attitude < 5){
                    System.out.println("You are eligible for scholarship");
                }
                else{
                    System.out.println("You are not eligible for scholarship");
                }
            }
        }
    }
}