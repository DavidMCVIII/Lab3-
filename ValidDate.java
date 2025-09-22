import java.util.Scanner;

/**
 * This program asks user input for a date in
 * the mm/dd/yyyy format. Then uses if else if 
 * statements and switch to determine whether
 * the date inputted is valid by determining
 * the correct number of days in the months, correct
 * number of months in a year and the correct 
 * number of days in February by leap or non leap year. 
 * Displays the message at the end if it is correct and if
 * incorrect will also display why it is invalid. 
 * 
 * @author David Castaneda, dcastaneda@student.sdccd.edu
 * @version v1.0
 * @since 09/21/2025
 */

public class ValidDate
{ 
    public static void main (String[] args){
        int month, day, year; //int vars for month, day, year
        String temp, output;//String vars for temp, output
        boolean isValid = false; //create an isValid flag set to false;
        
        Scanner keyboard = new Scanner(System.in);//Create a Scanner object
        keyboard.useDelimiter("/");//Update delimiter to "/" 09/16/2025 
        System.out.print("Enter date to validate in MM/DD/YYYY format: "); //Message to have users enter date in mm/dd/yyyy format
        
        month = keyboard.nextInt(); //use Scanner object to assign month
        day = keyboard.nextInt(); //use Scanner object to assign day
        temp = keyboard.nextLine().substring(1);
        year = Integer.parseInt(temp); //use Integer wrapper class to convert temp to int, year = Integer.parseInt(temp)
        output = " ";
        //ie, assigns "2022" to temp, if /2022 is in the buffer!
        
        //create a blank output, output = "";
        
        
        ////Create if-else if to look for when:
        ////Section 1, day is less than 1
        if (day < 1){ 
            output = "cannot have less than 1 day in a month."; //Update output to something like - Can never have less than 1 day in a month.
        }
        ////Section 2, day is larger than 31    
            else if (day > 31)
                output = "cannot have more than 31 days in a month"; //Update output to something like - Can never have more than 31 days in a month.
        
        
         ////Section 3, btw 1 and 31 days, can use a switch that evaluates months with intentional bleed through
        else{  
            switch(month){
                ////Cases for all 31 day months
                case 1:
                case 3:
                case 5: 
                case 7: 
                case 8: 
                case 10:
                case 12:
                    if(day <= 31)
                     isValid = true;
                    
                     break; //prevent bleed through here with ?
                     
                case 4:
                case 6:
                case 9:
                case 11:
                    if(day <= 30)  //replace X
                            isValid = true; //update isValid to true
                        else
                            output = "cannot have 31 days for this month";//Update output to something like - Can not have 31 days for this month.
                            break; //prevent bleed through here with ?
                        
                    
                ////This is February
                case 2:  
                        boolean isLeapYear = false;//create isLeapYear flag and set to false
                        if(year % 400 == 0 || (year % 4 == 0 &&! (year % 100 == 0)))  ////Carefully look at || and && combo
                            isLeapYear = true;//update isLeapYear flag to true
                            if (isLeapYear){ ////use isLeapYear flag
                                if(day <= 29) //Update X
                                    isValid = true;//Update isValid to true
                                else
                                    output = "cannot have more than 29 days";//Update output to something like - Can not have 30 or more days in a leap year.
                            }
                            else{  ////non-leap year
                                if(day <= 28) //Update X
                                    isValid = true;//Update isValid to true
                                else
                                    output = "cannot have 29 or more days in a non-leap year";//Update output to something like - Can not have 29 or more days in a non-leap year.
                            }
                        break;//prevent bleed through here with ?
                    ////end case 2:
                
                default:
                    output = "months have to be between 1 and 12";//Default case if month is not between 1 and 12
                     //Update output to something like - Months must be btw 1 and 12.
            }////End of switch
        }////End of else section for multibranch if-else if
        
        //// Output section using isValid flag
        if (isValid){
        System.out.println(month + " " + day + " " + year + " is a valid date");
    }//Print month/day/year is a valid date.
        else{
           System.out.println(month + " " + day + " " + year + " is not a valid date" + " " + output);//Print month/day/year is not a valid date. + output
    }////end main
}
}////end class
