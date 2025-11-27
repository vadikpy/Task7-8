package Task2;

public class Fish extends Animal {
    public String scaleType;


    public Fish() {
        super();
        this.scaleType = "Regular";
    }


    public Fish(String name, int age, double weight, String scaleType) {
        super(name, age, weight);
        this.scaleType = scaleType;
    }


    public Fish(String name, int age, String scaleType) {
        super(name, age);
        this.scaleType = scaleType;
    }

    @Override
    public void eat() {
        System.out.println(name + " the fish is eating ");
    }

    @Override
    public String getVoice() {
        return "Bul' bul'";
    }

    public void swim() {
        System.out.println(name + " is swimming in the water");
    }

    public String getScaleType() {
        return scaleType;
    }

    public void setScaleType(String scaleType) {
        this.scaleType = scaleType;
    }

    @Override
    public String toString() {
        return "Fish: " + super.toString() + ", Scale Type: " + scaleType;
    }
}
