package Task1;

public interface Salary {

    double salaryToPay_Sonin_73380(double hours, double rate);


    default double salaryForOvertime_Sonin_73380(double overtimeHours, double overtimeRate) {
        return overtimeHours * overtimeRate * 1.5; // 1.5x rate for overtime
    }


    static boolean shouldReceiveBonus_Sonin_73380(int yearsOfExperience) {
        return yearsOfExperience >= 5;
    }
}

