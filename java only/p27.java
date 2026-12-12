import java.util.Scanner;
import java.util.Random;
public class p27{
    public static void main(String[]args){
        Random rc = new Random();
        Scanner sc = new Scanner(System.in);
        int guess;
        int attempt = 0;
        int RandomNumber=rc.nextInt(0,10);
        System.out.println("HELLO EVERYONE THESE IS A NUMBER GUESSING GAME.");
        System.out.println("guess the number between 0 to 10");
        do{System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempt++;
            if(guess<RandomNumber){System.out.println("your guess is too low ,try again.");}
            else if(guess>RandomNumber){System.out.println("your guess is too high ,try again.");}
            else{System.out.println("your guess is correct.");}

        }while( guess !=RandomNumber);
        System.out.println("Congratulations! You guessed the number in " + attempt + " attempts.");
        sc.close();
    }
}