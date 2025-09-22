import java.util.Scanner;

/**
 * ProbChall_4 asks the user to input
 * 3 exam grades as integers.
 * Then calculates the average of the 3 tests.
 * Displays the average score plus the letter grade
 * using an if else statement to determine the correct 
 * letter grade. 
 * 
 * 
 * @author David Castaneda, dcastaneda@student.sdccd.edu
 * @version v1.0
 * @since 09/16/2025
 */
public class ProbChall4_
{
    public static void main (String[] args){
        
        int exam1, exam2, exam3; 
        double averageScore;
        char grade;
        
        Scanner keyboard = new Scanner (System.in);
           
        System.out.println("Enter score for exam 1: ");
            exam1 = keyboard.nextInt();   
        
        System.out.println("Enter score for exam 2: ");
            exam2 = keyboard.nextInt();
        
        System.out.println("Enter score for exam 3: ");
            exam3 = keyboard.nextInt();
        
        averageScore = (exam1+exam2+exam3)/3.0;
        
        if (averageScore >=90)
            grade = 'A';
        else if (averageScore >= 80)
            grade = 'B';
        else if (averageScore >= 70)
            grade = 'C';
        else if (averageScore >= 60)
            grade = 'D';
        else 
            grade = 'F';

        System.out.printf("With an average score of %.1f, your grade is %c\n", averageScore, grade);
        

        ////console output
        //Use printf along with %c and %.1f placeholders so that average is 1 decimal place and letter grade is on next line    
            
    }////end main
}////end class
