import java.util.Scanner;

public class SP{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter the marked price : ");
        float mpr = scan.nextFloat();
        
        System.out.print("Enter the category (A, B, C, D) : ");
        char category = scan.next().charAt(0);
        
        float discount;
        
        if(category == 'A'){
            discount = 60;
        }
        else if(category == 'B'){
            discount = 40;
        }
        else if(category == 'C'){
            discount = 20;
        }
        else if(category == 'D'){
            discount = 10;
        }
        else{
            System.out.print("Invalid category");
            return;
        }
        
        float sp = mpr - (mpr * discount / 100);
        System.out.print("Selling price : " +sp);
        
        scan.close();
    }
}