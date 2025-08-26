import java.util.*;

public class patternoperations {
    public static void patternoperations(Scanner sc) {
        menu.clearScreen();
        System.out.println();
        System.out.println("Pattern Operations:");
        System.out.println("Choose a pattern");
        System.out.println("1. pattern 1");
        System.out.println("2. pattern 2");
        System.out.println("3. pattern 3");
        System.out.println("4. pattern 4");
        System.out.println("5. pattern 5");
        System.out.println("6. pattern 6");
        System.out.println("7. pattern 7");
        System.out.println("8. pattern 8 ");
        System.out.println("9. Back to Main Menu");
        System.out.print("Enter your choice: ");
        int patternChoice = sc.nextInt();
        
        if (patternChoice >= 1 && patternChoice <= 8) {
            menu.clearScreen(); 
            displayPattern(patternChoice);
        } else if (patternChoice == 9) {
            return;
        } else {
            System.out.println("Invalid choice!");
        }
    }

    public static void displayPattern(int patternNumber) {
        switch (patternNumber) {
            case 1:
                pattern1();
                break;
            case 2:
                pattern2();
                break;
            case 3:
                pattern3();
                break;
            case 4:
                pattern4();
                break;
            case 5:
                pattern5();
                break;
            case 6:
                pattern6();
                break;
            case 7:
                pattern7();
                break;
            case 8:
                pattern8();
                break;
                
                
            default:
                System.out.println("Invalid pattern number.");
        }
    }

    
    public static void pattern1() {
        System.out.println("Pattern 1");
        int rows = 5;

        for (int i = 1; i <= rows; ++i) {  
        
        for (int j = 1; j <= i; ++j) { 
        
        System.out.print("@ "); 
        
        }
        
        System.out.println(); 
        
        }
        
        }
        
        

    
    public static void pattern2() {
        System.out.println("Pattern 2");
        int rows = 5;

        for(int i = rows; i >= 1; --i) {   

            for(int j = 1; j <= i; ++j) { 

                System.out.print("# "); 

            }

            System.out.println(); 

        }

    }



    
    public static void pattern3() {
        System.out.println("Pattern 3");
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    
    public static void pattern4() {
        System.out.println("Pattern 4:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 4; i >= 1; i--) {
            for (int j = 5; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

   
    public static void pattern5() {
        System.out.println("Pattern 5: ");
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

  
    public static void pattern6() {
        System.out.println("Pattern 6: ");
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // Pattern 7: Floyd's Triangle
    public static void pattern7() {
        System.out.println("Pattern 7:");
        int num = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }

    // Pattern 8: Right-angled triangle with numbers
    public static void pattern8() {
        System.out.println("Pattern 8:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

}

