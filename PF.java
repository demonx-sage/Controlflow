import java.util.Scanner;

public class PF{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the marks");
        int mks = scan.nextInt();
        
        String Marks = (mks >= 40) ? "Passed" : "Failed";
        System.out.println(Marks);
    }
}