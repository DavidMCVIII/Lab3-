import java.util.Scanner; //import scanner class 

/**
 * ProbChall
 * will read a user input for a number between 1 and 3 
 * using Scanner. 
 * Use the switch statement to determine
 * which Roman numeral must be displayed between 1 and 3. 
 * Also use default to display a message if the number is not
 * valid. 
 * 
 * 
 * @author David Castaneda, dcastaneda@student.sdccd.edu
 * @version v1.0
 * @since 09/16/2025
 */
public class ProbChall
{
        public static void main (String[] args){ 
        int number; //declare number variable 
        
        Scanner keyboard = new Scanner(System.in); //create a new scanner object 
        
        System.out.print("Enter a number between 1 and 3 and I will convert to Roman numeral: "); //get user to input a number 
        number = keyboard.nextInt();
           
        
        switch(number)
        {
            case 1:
                System.out.println("1 converted to Roman numeral is I");
            break;  //never use continues or breaks except in a switch. if not will bleed down to other statement.  
            ////Repeat for cases 2&3
            case 2:
                System.out.println("2 converted to Roman numeral is II");
            break;
            
            case 3:
                System.out.println("3 converted to Roman numeral is III");
            break;
            
            default: 
                System.out.println(number + " " + "was not a valid number, you must enter a number between 1 and 3.");
            //Message to user indicating <input-what was entered> + was not not a valid number, must be btw 1->3

        }
    }
}
