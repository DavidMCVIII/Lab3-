import java.util.Scanner;

/**
 * This program uses Scanner to get 3 numbers input from user.
 * Then uses nested if statements to order the numbers inputted
 * from smallest to largest. Will then display the numbers entered 
 * in order from smallest to largest. 
 * 
 * @author David Castaneda, dcastaneda@student.sdccd.edu
 * @version v1.0
 * @since date 09/20/2025
 */

public class Sorting
{
    public static void main (String[] args)
    {
        int n1, n2, n3;
        int min, mid, max; 
        
        Scanner keyboard = new Scanner (System.in); 
        System.out.println("Please enter 3 integers to be sorted ");
        
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();
        
        //figure out if n1 is smallest
        if (n1 <= n2 && n1 <= n3)
        {
            min = n1; 
            if (n2 <= n3){
            mid = n2;
            max = n3;
        }
            else {
            mid = n3;
            max = n2;
        }
    }
//figure out if n2 is smallest
    
        else if (n2 <= n1 && n2 <= n3)
        {
            min = n2; 
            if (n1 <= n3){
            mid = n1;
            max = n3;}
            else{
            max = n1;
            mid = n3; }
        }
        
            //if n3 is smallest 
            else 
        {
            min = n3;
            if (n1 <= n2){
                mid = n1;
                max = n2;}
                else 
                {
                    mid = n2;
                    max = n1;
                }
            }
            
        System.out.println("The numbers in order are " + min + " " + mid + " " + max);
   
    
    }
}