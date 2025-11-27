package Task2;

public class Blowfish extends Fish implements AnimalBehavior,AnimalMove {
    public boolean isPoisonous;


    public Blowfish() {
        super();
        this.isPoisonous = true;
    }


    public Blowfish(String name, int age, double weight, String scaleType, boolean isPoisonous) {
        super(name, age, weight, scaleType);
        this.isPoisonous = isPoisonous;
    }


    public Blowfish(String name, boolean isPoisonous) {
        super(name, 0, "Huge");
        this.isPoisonous = isPoisonous;
    }

    @Override
    public void eat() {
        System.out.println(name + " the blowfish is eating prawns");
    }

    @Override
    public String getVoice() {
        return "Blub blub";
    }

    public void inflate() {
        System.out.println(name + " is inflating to defends");
    }

    @Override
    public void sleep() {
        System.out.println(name + " the blowfish is resting in  ocean");
    }

    @Override
    public void move() {
        System.out.println(name + "Blowfish swim");
    }

    public boolean getIsPoisonous() {
        return isPoisonous;
    }

    public void setIsPoisonous(boolean isPoisonous) {
        this.isPoisonous = isPoisonous;
    }

    public String isPoisoned(boolean isPoisonous){
        if(isPoisonous == true){
            return "Yes";
        }
        else return "No";
    }

    @Override
    public String toString() {
        return "Blowfish: " + super.toString() + ", Poisonous: " + isPoisoned(isPoisonous);
    }
}
