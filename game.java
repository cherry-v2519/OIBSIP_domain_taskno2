import java.util.Scanner;
import java.util.Random;
public class game
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Random ran=new Random();
        int rounds=4;
        int totalScore=0;
        System.out.println("Number Guessing Game");
        for(int r=1;r<=rounds;r++)
        {
            int randomnumber=ran.nextInt(100)+1;
            System.out.println("Round: "+r);
            int attempts=0;
            int maxattempts=3;
            boolean guess=false;
            while(attempts<=maxattempts)
            {
                System.out.println("Guess a Number: ");
                int n=sc.nextInt();
                int score=0;
                attempts++;
                if(n==randomnumber)
                {
                    System.out.println("Correct");
                    score=(maxattempts-attempts+1)*10;
                    totalScore+=score;
                    System.out.println("Score: "+totalScore);
                    guess=true;
                    break;            
                }
                else if(n>randomnumber)
                System.out.println("too high");
                else
                {
                    System.out.println("too low");
                }
            }
                if(guess==false)
                {
                    System.out.println("Too many attempts");
                    System.out.println("Random number is: "+randomnumber);
                }
        }
        System.out.println("Game over");
        System.out.println("total score after 3 rounds"+totalScore);
    }
}