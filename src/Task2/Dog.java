package Task2;

public class Dog extends Mammal implements AnimalBehavior, AnimalMove {
    public String breed;


    public Dog() {
        super();
        this.breed = "Mixed";
    }


    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }


    public Dog(String name, String breed) {
        super(name, 0, "Brown");
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println(name + " the dog is eating meat");
    }

    @Override
    public String getVoice() {
        return "Woof woof";
    }

    public void bark() {
        System.out.println(name + " is barking loud");
    }

    @Override
    public void sleep() {
        System.out.println(name + " the dog is sleeping in its bed");
    }


    @Override
    public void move() {
        System.out.println("Dog run");
    }



    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return "Dog: " + super.toString() + ", Breed: " + breed;
    }
}
