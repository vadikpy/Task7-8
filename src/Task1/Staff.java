package Task1;

import java.util.Scanner;

public class Staff extends Person implements Salary {
    private String education_Sonin_73380;
    private String position_Sonin_73380;

    public void initialize1() {
        super.initialize();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter education: ");
        education_Sonin_73380 = scanner.nextLine();

        System.out.print("Enter position: ");
        position_Sonin_73380 = scanner.nextLine();
    }

    public void print1() {
        super.print();
        System.out.println("Education: " + education_Sonin_73380);
        System.out.println("Position: " + position_Sonin_73380);

    }


    @Override
    public double salaryToPay_Sonin_73380(double hours, double rate) {
        return hours * rate;
    }


}