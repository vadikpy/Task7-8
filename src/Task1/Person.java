package Task1;

import java.util.Scanner;

public class Person {
     String surname_Sonin_73380;
     String firstName_Sonin_73380;
     String street_Sonin_73380;
     String zipCode_Sonin_73380;
     String city_Sonin_73380;

    public void initialize() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter surname: ");
        surname_Sonin_73380 = scanner.nextLine();

        System.out.print("Enter first name: ");
        firstName_Sonin_73380 = scanner.nextLine();

        System.out.print("Enter street: ");
        street_Sonin_73380 = scanner.nextLine();

        System.out.print("Enter zip code: ");
        zipCode_Sonin_73380 = scanner.nextLine();

        System.out.print("Enter city: ");
        city_Sonin_73380 = scanner.nextLine();
    }

    public void print() {
        System.out.println("Personal Information");
        System.out.println("Name: " + firstName_Sonin_73380 + " " + surname_Sonin_73380);
        System.out.println("Address: " + street_Sonin_73380);
        System.out.println("Zip Code: " + zipCode_Sonin_73380);
        System.out.println("City: " + city_Sonin_73380);
    }
}