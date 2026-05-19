import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Random ran = new Random();
        Scanner scanner = new Scanner(System.in);
        

        System.out.println("Your guess is...: " );

        int guess = scanner.nextInt();
        if (guess == ran.nextInt(10)) {
        //if (guess == 10) {
            System.out.println("You win!");
        } else {
            System.out.println("you lose!");

            scanner.close();
        }
    }

}