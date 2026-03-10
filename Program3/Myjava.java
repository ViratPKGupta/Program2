import java.util.Random;

public class Myjava {

    public static void main(String[] args) {
        Random random = new Random();

        System.out.println("Generating 5 random numbers:");

        for (int i = 1; i <= 5; i++) {
            int number = random.nextInt(100); // 0–99
            System.out.println("Random Number " + i + ": " + number);
        }
    }
}
