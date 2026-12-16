/*
Program: EvensAndOdds.java          December 16, 2026

Purpose: Create a RandomStats application that generates 500 random numbers between
0 and 9 and then displays the number of occurrences of each number.

Author: Denys K.
School: CHHS
Course: CSE 2120 Data Structures 1
 
*/

package Mastery;

import java.util.Random;

import java.util.Scanner;

public class RandomStats {
	
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        Random rand = new Random();
        
        //array
        int[] numbers = new int[500];
        
        //array of occurrences
        int[] count = new int[10];
        
        
        //cycle to generate 500 numbers (0-9) 
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(10);
        }
        
        for (int i = 0; i < numbers.length; i++) {
            int cur = numbers[i];
            count[cur]++; 
        }
        
        // output
        System.out.println("Number \t Occurrences");
        for (int i = 0; i < count.length; i++) {
            System.out.println(i + "\t" + count[i]);
        }
        
      }
    }

/* Screen Dump

Number 	 Occurrences
0		 57
1		 41
2		 47
3		 55
4		 52
5		 42
6		 47
7		 43
8		 62
9		 54

 */
