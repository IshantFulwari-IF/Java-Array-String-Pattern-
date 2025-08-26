import java.util.*;

public class stringoperations {
    public static void stringoperations(Scanner sc) {
        menu.clearScreen();
        System.out.println();
        System.out.println("String Operations:");
        System.out.println("1. Searching");
        System.out.println("2. Sorting");
        System.out.println("3. Delete character at  position");
        System.out.println("4. Delete substring");
        System.out.println("5. Reverse a string");
        System.out.println("6. Convert to uppercase");
        System.out.println("7. Convert to lowercase");
        System.out.println("8. Back to Main Menu");
        System.out.print("Enter your choice: ");
        int stringChoice = sc.nextInt();
        sc.nextLine(); // Consume the newline character

        switch (stringChoice) {
            case 1:
                stringSearch(sc);
                break;
            case 2:
                stringSorting(sc);
                break;
            case 3:
                stringDeletion(sc);
                break;
            case 4:
                deleteSubstring(sc);
                break;
            case 5:
                reverseString(sc);
                break;
            case 6:
                convertToUppercase(sc);
                break;
            case 7:
                convertToLowercase(sc);
                break;
            case 8:
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // 1
    public static void stringSearch(Scanner sc) {
        System.out.print("Enter the main string: ");
        String mainString = sc.nextLine();
        System.out.print("Enter the substring to search: ");
        String substring = sc.nextLine();

        if (mainString.contains(substring)) {
            System.out.println("Substring found at index: " + mainString.indexOf(substring));
        } else {
            System.out.println("Substring not found.");
        }
    }

    //2
    public static void stringSorting(Scanner sc) {
        System.out.print("Enter the string to sort: ");
        String input = sc.nextLine();
        char[] charArray = input.toCharArray();
        Arrays.sort(charArray);
        System.out.println("Sorted string: " + new String(charArray));
    }

    // 3
    public static void stringDeletion(Scanner sc) {
        System.out.print("Enter the string: ");
        String input = sc.nextLine();
        System.out.print("Enter the position of character to delete (0-based index): ");
        int position = sc.nextInt();

        if (position < 0 || position >= input.length()) {
            System.out.println("Invalid position.");
        } else {
            String updatedString = input.substring(0, position) + input.substring(position + 1);
            System.out.println("String after deletion: " + updatedString);
        }
    }

    // 4
    public static void deleteSubstring(Scanner sc) {
        System.out.print("Enter the main string: ");
        String mainString = sc.nextLine();
        System.out.print("Enter the substring to delete: ");
        String substring = sc.nextLine();

        String updatedString = mainString.replace(substring, "");
        System.out.println("String after deletion of substring: " + updatedString);
    }

    // 5
    public static void reverseString(Scanner sc) {
        System.out.print("Enter the string to reverse: ");
        String input = sc.nextLine();
        String reversedString = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed string: " + reversedString);
    }

    // 6
    public static void convertToUppercase(Scanner sc) {
        System.out.print("Enter the string: ");
        String input = sc.nextLine();
        String upperCaseString = input.toUpperCase();
        System.out.println("Uppercase string: " + upperCaseString);
    }

    // 7
    public static void convertToLowercase(Scanner sc) {
        System.out.print("Enter the string: ");
        String input = sc.nextLine();
        String lowerCaseString = input.toLowerCase();
        System.out.println("Lowercase string: " + lowerCaseString);
    }
}
