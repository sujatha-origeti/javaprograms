import java.util.Random;
import java.util.Scanner;
public class GuessGameLevel1{
public static void main(String[] args){
Random random = new Random();
Scanner sc = new Scanner(System.in);
int number =random.nextInt(100)+1;
int guess=0;
System.out.println("Guess a number between 1 and 100");
while(guess !=number){
System.out.println("enter your guess: ");
guess=sc.nextInt();
if(guess > number){
System.out.println("Too high!");
} else if(guess < number){
System.out.println("Too low!");
}
else{
System.out.println("*** Correct! You Won! ***");
}
}
sc.close();
}
}