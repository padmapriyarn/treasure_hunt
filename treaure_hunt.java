import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int health = 100;
        int coin = 0;
        boolean gameover = false;
        Scanner scan = new Scanner(System.in);

        System.out.println("=== Treasure Hunt ===");
        System.out.println("Health: " + health);
        System.out.println("Coins: " + coin);

        while (!gameover) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Fight a monster");
            System.out.println("2. Search for treasure");
            System.out.println("3. Rest");
            System.out.println("4. Check status");
            System.out.println("5. Quit");

            int choice = scan.nextInt();

            if (choice == 1) {
                health -= 20;
                coin += 10;
                System.out.println("You fought a monster! Health: " + health + ", Coins: " + coin);
            } else if (choice == 2) {
                health -= 10;
                coin += 20;
                System.out.println("You found treasure! Health: " + health + ", Coins: " + coin);
            } else if (choice == 3) {
                health += 15;
                coin -= 5;
                System.out.println("You rested. Health: " + health + ", Coins: " + coin);
            } else if (choice == 4) {
                System.out.println("Status -> Health: " + health + ", Coins: " + coin);
            } else if (choice == 5) {
                System.out.println("You quit the game.");
                gameover = true;
            } else {
                System.out.println("Invalid choice. Try again.");
            }

        }
            if (health <= 0) {
                System.out.println("You lost! Health reached 0.");
                gameover = true;
            } else if (coin >= 100) {
                System.out.println("Congratulations! You win! Coins reached 100.");
                gameover = true;
            }


        scan.close();
    }
}
