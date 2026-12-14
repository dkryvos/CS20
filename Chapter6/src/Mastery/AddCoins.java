/*
Program: AddCoins.java          December 6, 2026

Purpose: Create an AddCoins application that prompts the user for the number of pennies, nickels, dimes,
and quarters, and then displays their total dollar amount. The AddCoins application should include
a getDollarAmount() method that has four int parameters corresponding to the number of pennies,
nickels, dimes, and quarters, and returns a String that corresponds to the dollar value of the coins.

Author: Denys K.
School: CHHS
Course: CSE 2110 Procedural Programming 1
 
*/

package Mastery;

import java.util.Scanner;

public class AddCoins {
	public static String getDollarAmount(int pennies, int nickels, int dimes, int quarters) {
	    int totalCents = pennies + (nickels*5) + (dimes*10) + (quarters*25);
	    
	    //total dollar amount
	    int dollars = totalCents / 100;
	    
	    //total cents amount
	    int cents = totalCents % 100;
	    	
	    //if its less than 10 cents its only one digit (.0X)
	    if (cents < 10) {
	        return "$" + dollars + ".0" + cents;
	    }
	    return "$" + dollars + "." + cents;
	}
	
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter your total coins:");

        //ask user to input total quarters amount
        System.out.print("Quarters: ");
        int quarters = input.nextInt();

        //ask user to input total dimes amount
        System.out.print("Dimes: ");
        int dimes = input.nextInt();

        //ask user to input total nickles amount
        System.out.print("Nickels: ");
        int nickels = input.nextInt();

        //ask user to input total pennies amount
        System.out.print("Pennies: ");
        int pennies = input.nextInt();

        //call the method and return string
        String total = getDollarAmount(pennies, nickels, dimes, quarters);
        
        //output
        System.out.println("Total: " + total);
    }
}

/* Screen Dump

Enter your total coins:
Quarters: 3
Dimes: 2
Nickels: 1
Pennies: 8
Total: $1.08

 */
