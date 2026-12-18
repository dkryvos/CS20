/*
Program: Adder.java          December 18, 2026

Purpose: The Adder game prompts a player for the answer to an addition problem. The Adder game creates a problem from
two randomly selected integers between 0 and 20. Adder allows the player three tries to enter a correct answer.
If the correct answer is entered on the first try, the player is awarded 5 points. If the correct answer is
entered on the second try, 3 points are awarded. The correct answer on the third try earns 1 point.
If after three tries, the correct answer is still not entered, the player receives no points and
the correct answer is displayed. The game continues until 999 is entered as an answer.
At the end of the game, Adder displays the player’s score. 

Author: Denys K.
School: CHHS
Course: CSE 3120 Object-Oriented Programming 1
 
*/

package Mastery;

import java.util.Scanner;
import java.util.Random;

public class Adder {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        boolean playing = true;

        while (playing) {

            int num1 = random.nextInt(21);
            int num2 = random.nextInt(21);

            int answer = num1 + num2;

            System.out.print(num1 + " + " + num2 + " = ");
            int guess = input.nextInt();

            if (guess == 999) {
                playing = false;
            }
            else {

                for (int attempt = 1; attempt <= 3; attempt++) {

                    if (guess == answer) {

                        if (attempt == 1) {
                            score += 5;
                        }
                        else if (attempt == 2) {
                            score += 3;
                        }
                        else {
                            score += 1;
                        }

                        break;
                    }

                    else {

                        if (attempt == 3) {
                            System.out.println("Wrong answer. The correct answer is: " + answer);
                        }
                        else {
                            System.out.print("Wrong answer. Enter another answer: ");
                            guess = input.nextInt();

                            if (guess == 999) {
                                playing = false;
                                break;
                            }
                        }
                    }
                }
            }
        }

        System.out.println("Your score is: " + score);
    }
}


/* Screen Dump

5 + 6 = 11
2 + 8 = 28
Wrong answer. Enter another answer: 4
Wrong answer. Enter another answer: 10
8 + 8 = 16
17 + 16 = 999
Your score is: 11

 */
