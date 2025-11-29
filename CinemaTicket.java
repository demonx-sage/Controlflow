import java.util.Scanner;

public class CinemaTicket{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        double totalprice ;
        
        System.out.println("Choose Age group (Child/Adult/Senior)");
        String AgeGroup = scan.nextLine();
        
        System.out.println("Choose Movie language (English/Nepali/Hindi)");
        String Language = scan.nextLine();
        
        System.out.println("Are you a student? (Yes/No)");
        String Student = scan.nextLine();
        
        System.out.println("Festival day? (Yes/No)");
        String Festival = scan.nextLine();
        
        switch(AgeGroup)
        {
            case "Child" :
            totalprice = 150.0;
            break;
            case "Adult" :
            totalprice = 250.0;
            break;
            case "Senior" :
            totalprice = 200.0;
            break;
            default : System.out.println("Invalid age group");
            return;
        }
        
        switch(Language)
        {
            case "English" :
            totalprice += 100.0;
            System.out.println("English Surcharge (+Rs. 100): Rs. " + totalprice);
            break;
            case "Hindi" :
            totalprice = 50.0;
            System.out.println("Hindi Surcharge (+Rs. 50): Rs. " + totalprice);
            break;
            case "Nepali" :
            System.out.println("Nepali Movie : No Surcharge is required. ");
            break;
            default :
            System.out.println("The language is not available so no surcharge is applicable.");
            return;
        }
        
        if(Student.equals("Yes"))
        {
            double studentDiscount = totalprice * 0.20;
            totalprice -= studentDiscount;
            System.out.println("Student Discharge : Rs. " + studentDiscount);
        }
        
        if(Festival.equals("Yes"))
        {
            double festivalDiscount = totalprice * 0.15;
            totalprice -= festivalDiscount;
            System.out.println("Festival Discharge : Rs. " + festivalDiscount);
        }
        
        System.out.println("Final Total Ticket Price : Rs. " + totalprice);
    }
}