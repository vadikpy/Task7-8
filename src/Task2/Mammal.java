package Task2;

public abstract class Mammal extends Animal {
    public String furColor;


    public Mammal() {
        super();
        this.furColor = "Grey";
    }


    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }


    public Mammal(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    @Override
    public void eat() {
        System.out.println(name + " the mammal is eating");
    }

    @Override
    public String getVoice() {
        return "Hehehehe ";
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    public abstract void move();

    @Override
    public String toString() {
        return "Mammal: " + super.toString() + ", Fur Color: " + furColor;
    }
}
