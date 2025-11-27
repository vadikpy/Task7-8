package Task2;

public class Pigeon extends Bird implements AnimalBehavior, AnimalMove {
    public String species;


    public Pigeon() {
        super();
        this.species = "Regular Pigeon";
    }


    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }


    public Pigeon(String name, String species) {
        super(name, 0, "Gray");
        this.species = species;
    }

    @Override
    public void eat() {
        System.out.println(name + " the pigeon is eating grains and bread");
    }

    @Override
    public String getVoice() {
        return "Coo coo";
    }

    public void coo() {
        System.out.println(name + " is cooing softly");
    }

    @Override
    public void sleep() {
        System.out.println(name + " the pigeon is sleeping on bench");
    }

    @Override
    public void move() {
        System.out.println("Pigeon fly");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public String toString() {
        return "Pigeon: " + super.toString() + ", Species: " + species;
    }
}
