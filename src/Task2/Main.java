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


        System.out.println("-Animal Information-\n");

        for (int i = 0; i < animals.length; i++) {
            System.out.println("Animal №" + (i + 1) + ":");
            System.out.println(animals[i].toString());
            System.out.println("Voice: " + animals[i].getVoice());
            animals[i].eat();


            if (animals[i] instanceof Dog) {

                ((Dog) animals[i]).bark();

            }
            else if (animals[i] instanceof Pigeon) {

                ((Pigeon) animals[i]).fly();
                ((Pigeon) animals[i]).coo();
            }
            else if (animals[i] instanceof Blowfish) {

                ((Blowfish) animals[i]).inflate();
            }

            System.out.println();
        }
    }
}
