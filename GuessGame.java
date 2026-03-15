import java.util.*;

class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int number = r.nextInt(100) + 1;

        while(true) {
            System.out.print("Guess number (1-100): ");
            int guess = sc.nextInt();

            if(guess < number)
                System.out.println("Too low!");
            else if(guess > number)
                System.out.println("Too high!");
            else {
                System.out.println("Correct!");
                break;
            }
        }
    }
}