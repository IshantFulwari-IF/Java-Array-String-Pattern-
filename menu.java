import java.util.*;

public class menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mainChoice;
        int continueChoice;
        
        do {
            clearScreen();
            System.out.println();
            System.out.println("Main Menu:");
            System.out.println("1. Patterns");
            System.out.println("2. Arrays"); 
            System.out.println("3. Strings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            mainChoice = sc.nextInt();
            switch (mainChoice) {
                case 1:
                patternoperations.patternoperations(sc); 
                    break;
                case 2:
                arrayoperations.arrayoperations(sc);
                    break;
                case 3:
                stringoperations.stringoperations(sc);  
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

            if (mainChoice != 4) {
                System.out.print("Do you want to go back to the main menu? Press 1 for Yes, any other key for No: ");
                continueChoice = sc.nextInt();
                if (continueChoice != 1) {
                    mainChoice = 4;
                }
            }

        } while (mainChoice != 4);
        
        sc.close();
    }
    // Clear screen method
    public static void clearScreen() {
       System.out.print("");  
        System.out.flush();
    }
}
