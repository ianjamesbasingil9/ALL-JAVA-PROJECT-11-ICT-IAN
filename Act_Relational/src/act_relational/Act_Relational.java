package act_relational;

import java.util.Scanner;

public class Act_Relational {

    /**
     * @author IAN JAMES BASINGIL
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("ENTER FIRST NAME");
        String name1 = scanner.nextLine();
        System.out.print("Enter " + name1 + "`s age: ");
        int age1 = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        System.out.println("ENTER SECOND NAME");
        String name2 = scanner.nextLine();
        System.out.print("Enter " + name2 + "`s age: ");
        int age2 = scanner.nextInt();

        // Relational operations
        System.out.println("\n--- RELATIONAL OPERATIONS ---");
        System.out.println(age1 + " > " + age2 + " : " + (age1 > age2));
        System.out.println(age1 + " < " + age2 + " : " + (age1 < age2));
        System.out.println(age1 + " == " + age2 + " : " + (age1 == age2));
        System.out.println(age1 + " != " + age2 + " : " + (age1 != age2));
        System.out.println(age1 + " >= " + age2 + " : " + (age1 >= age2));
        System.out.println(age1 + " <= " + age2 + " : " + (age1 <= age2));

        scanner.close();
    }
}