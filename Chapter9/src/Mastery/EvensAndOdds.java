/*
Program: EvensAndOdds.java          December 14, 2026

Purpose: Create an EvensAndOdds application that generates 25 random integers between 0 and 99 and then
displays all the evens on one line and all the odds on the next line. 

Author: Denys K.
School: CHHS
Course: CSE 2120 Data Structures 1
 
*/

package Mastery;

import java.util.Random;

import java.util.Scanner;

public class EvensAndOdds {
	
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        Random rand = new Random();
        
        //array
        int[] numbers = new int[25];
        
        //cycle to generate 25 numbers (0-99) 
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100);
        }
        
        
        //output all odd numbers 
        System.out.println("ODD:");
        for (int num : numbers) {
            if (num % 2 != 0) {
                System.out.print(num + " ");
            }
        }
        
        System.out.println();
        
        //output all even numbers 
        System.out.println("EVEN:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
          }    
       }
    }

/* Screen Dump

ODD:
75 31 83 61 99 51 17 47 55 25 85 
EVEN:
32 28 80 0 2 60 86 8 50 76 12 30 0 36 

 */
