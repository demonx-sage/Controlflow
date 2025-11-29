import java.util.Scanner;

public class GPAtoGrade{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the GPA : ");
        float GPA = scan.nextFloat();
        
        if(GPA < 0.0 || GPA > 4.0){
            System.out.println("Error the GPA must be between 0.0 and 4.0");
            return;
        }
        
        String grade;
        if(GPA > 3.6){
            grade = "A+";
        }
        else if(GPA > 3.2){
            grade = "A";
        }
        else if(GPA > 3.0){
            grade = "B";
        }
        else if(GPA > 2.8){
            grade = "C";
        }
        else if(GPA > 2.4){
            grade = "D";
        }
        
        else{
            grade = "Fail";
        }
        System.out.println("Your grade is " + grade);
    }
}