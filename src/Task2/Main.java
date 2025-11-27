package Task2;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[6];

        animals[0] = new Dog("Sharik", 7, 15, "Grey", "Pitbull");
        animals[1] = new Dog("Nice", "Golden Retriever");
        animals[2] = new Pigeon("Stich", 1, 0.5, "Gray", "King");
        animals[3] = new Pigeon("Kesha", "Strasser pigeon");
        animals[4] = new Blowfish("Fishik", 2, 0.5, "Spiny", true);
        animals[5] = new Blowfish("Bubble", false);




        System.out.println("AnimalBehavior Interface (sleep method)");
        AnimalBehavior[] behaviorAnimals = new AnimalBehavior[3];
        behaviorAnimals[0] = new Dog("Sharik", "Pitbull");
        behaviorAnimals[1] = new Pigeon("Dove", "White Dove");
        behaviorAnimals[2] = new Blowfish("Spike", true);

        for (int i = 0; i < behaviorAnimals.length; i++) {
            behaviorAnimals[i].sleep();
        }

        System.out.println();


        System.out.println("AnimalMove Interface (move method)");
        for (Animal animal : animals) {
            if (animal instanceof AnimalMove) {
                ((AnimalMove) animal).move();
            }
        }

        System.out.println();

        System.out.println("AnimalName Interface (static name method)");
        for (Animal animal : animals) {
            AnimalName.name(animal.getName());
        }

        System.out.println();

        System.out.println("Combined Demo");
        for (Animal animal : animals) {
            System.out.println(animal.toString());
            System.out.println("Voice: " + animal.getVoice());
            animal.eat();

            if (animal instanceof AnimalBehavior) {
                ((AnimalBehavior) animal).sleep();
            }

            if (animal instanceof AnimalMove) {
                ((AnimalMove) animal).move();
            }

            System.out.println();
        }
    }
}