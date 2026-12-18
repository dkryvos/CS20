/*
Program: EvensAndOdds.java          December 14, 2026

Purpose: Create an EvensAndOdds application that generates 25 random integers between 0 and 99 and then
displays all the evens on one line and all the odds on the next line. 

Author: Denys K.
School: CHHS
Course: CSE 2120 Data Structures 1
 
*/

package Mastery;
import java.util.Scanner;

public class DigitExtractor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        
        Num num = new Num(number);
        char pick;

        do {
            System.out.println("show (W)hole number.");
            System.out.println("show (O)nes place number.");
            System.out.println("show (T)ens place number.");
            System.out.println("show (H)undreds place number.");
            System.out.println("(Q)uit");
            System.out.print("Enter your choice: ");
            pick = input.next().toUpperCase().charAt(0);

            if (pick == 'W') {
                System.out.println("The whole number is: " + num.getWholeNumber());
            } else if (pick == 'O') {
                System.out.println("The ones place digit is: " + num.getOnes());
            } else if (pick == 'T') {
                System.out.println("The tens place digit is: " + num.getTens());
            } else if (pick == 'H') {
                System.out.println("The hundreds place digit is: " + num.getHundreds());
            } else if (pick == 'Q') {
                // Quits the loop
            }
            
            System.out.println();
        } while (pick != 'Q');

    }
}

class Num {
    private int number;

    public Num(int number) {
        this.number = number;
    }

    public int getWholeNumber() {
        return number;
    }

    public int getOnes() {
        return Math.abs(number) % 10;
    }

    public int getTens() {
        return (Math.abs(number) / 10) % 10;
    }

    public int getHundreds() {
        return (Math.abs(number) / 100) % 10;
    }
}


/* Screen Dump

Enter an integer: 123
show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter your choice: h
The hundreds place digit is: 1

show (W)hole number.
show (O)nes place number.
show (T)ens place number.
show (H)undreds place number.
(Q)uit
Enter your choice: q

 */
