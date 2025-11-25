package animals;

public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[7];

        zoo[0] = new Mammal();
        zoo[1] = new Mammal("Molly", 5, 20.5, "black"); // full mammal
        zoo[2] = new Dog("Buddy", "Labrador"); // partial dog
        zoo[3] = new Dog("Rex", 3, 30.0, "golden", "Golden Retriever"); // full dog
        zoo[4] = new Pigeon("Pip", "homing pigeon"); // partial pigeon
        zoo[5] = new Blowfish("Bubbles", 2, 1.2, "saltwater", true); // full blowfish
        zoo[6] = new Fish("Nemo", "saltwater"); // partial fish

        System.out.println("\nZoo roster:\n");
        for (Animal a : zoo) {
            System.out.println(a);
        }

        System.out.println("\nSelected behaviors:\n");

        zoo[2].eat();
        System.out.println(zoo[3].getName() + " says: " + zoo[3].getVoice());

        if (zoo[2] instanceof Dog) {
            Dog d = (Dog) zoo[2];
            d.fetch("ball");
        }

        if (zoo[4] instanceof Pigeon) {
            Pigeon p = (Pigeon) zoo[4];
            p.findHome();
            p.fly();
        }

        if (zoo[5] instanceof Blowfish) {
            Blowfish b = (Blowfish) zoo[5];
            b.inflate();
            b.swim();
            System.out.println("Is " + b.getName() + " poisonous? " + b.isPoisonous());
        }

        if (zoo[1] instanceof Mammal) {
            ((Mammal) zoo[1]).nurseYoung();
        }

        if (zoo[6] instanceof Fish) {
            ((Fish) zoo[6]).swim();
        }
        AnimalBehavior[] behaviorArray = new AnimalBehavior[3];
        behaviorArray[0] = new Dog("Max", "Bulldog");
        behaviorArray[1] = new Pigeon("Sky", "city pigeon");
        behaviorArray[2] = new Blowfish("Spike", true);

        System.out.println("\nsleep() method:\n");
        for (AnimalBehavior ab : behaviorArray) {
            ab.sleep();
        }
        System.out.println("\nmove() method:\n");
        for (Animal a : zoo) {
            a.move();
        }
        System.out.println("\nname() static method:\n");
        for (Animal a : zoo) {
            AnimalName.name(a.getName());
        }
        System.out.println("\nThanks for your attention :)\n");
    }
}
