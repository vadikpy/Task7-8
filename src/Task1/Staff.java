package Task1;

import java.util.Scanner;

public class Staff extends Person {
     String education;
     String position;

    public void initialize1() {
        super.initialize();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter education: ");
        education = scanner.nextLine();

        System.out.print("Enter position: ");
        position = scanner.nextLine();
    }

    public void print1() {
        super.print();
        System.out.println("Education: " + education);
        System.out.println("Position: " + position);

    }
}