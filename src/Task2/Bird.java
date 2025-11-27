package Task2;

public class Bird extends Animal {
    public String color;


    public Bird() {
        super();
        this.color = "White";
    }


    public Bird(String name, int age, double weight, String color) {
        super(name, age, weight);
        this.color = color;
    }


    public Bird(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    @Override
    public void eat() {
        System.out.println(name + " the bird is eating");
    }

    @Override
    public String getVoice() {
        return "Chick chick";
    }

    public void fly() {
        System.out.println(name + " is flying");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Bird - " + super.toString() + ", Color: " + color;
    }
}
