package Task1;

import java.util.Scanner;

public class Person {
    String surname;
    String firstname;
    String street;
    String zipcode;
    String city;

    public void initialize() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter surname: ");
        surname = scanner.nextLine();

        System.out.print("Enter first name: ");
        firstname = scanner.nextLine();

        System.out.print("Enter street: ");
        street = scanner.nextLine();

        System.out.print("Enter zip code: ");
        zipcode = scanner.nextLine();

        System.out.print("Enter city: ");
        city = scanner.nextLine();
    }

    public void print() {
        System.out.println("\nPersonal Information:");
        System.out.println("Name: " + firstname + " " + surname);
        System.out.println("Address: " + street);
        System.out.println("Zip Code: " + zipcode);
        System.out.println("City: " + city);
    }
}