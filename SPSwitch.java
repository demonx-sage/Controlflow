import java.util.Scanner;

public class SPSwitch{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter the marked price : ");
        float mpr = scan.nextFloat();
        
        System.out.print("Enter the category (A, B, C, D) : ");
        char category = scan.next().charAt(0);
        
        float discount;
        
        switch(category){
            case 'A' : discount = 0.60f; break;
            case 'B' : discount = 0.40f; break;
            case 'C' : discount = 0.20f; break;
            case 'D' : discount = 0.10f; break;
            default : discount = 0.00f; break;
        }
        
         float sp = mpr - (mpr * discount / 100);
         System.out.print("Selling price : " +sp);
         
         scan.close();
    }
}