package Lab9;
import java.util.Scanner;
import java.util.Random;
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Player 1, enter any number: ");
        int p1Input = sc.nextInt();
        System.out.print("Player 2, enter any number: ");
        int p2Input = sc.nextInt();
        int p1Random = rand.nextInt(100); 
        int p2Random = rand.nextInt(100);
        System.out.println("\nPlayer 1 random number: " + p1Random);
        System.out.println("Player 2 random number: " + p2Random);
        if (p1Random > p2Random) {
            int points = p1Random - p2Random;
            System.out.println("Player 1 wins!");
            System.out.println("Points earned: " + points);
        } 
        else if (p2Random > p1Random) {
            int points = p2Random - p1Random;
            System.out.println("Player 2 wins!");
            System.out.println("Points earned: " + points);
        } 
        else {
            System.out.println("It's a tie!");
        }
        sc.close();
    }
}
