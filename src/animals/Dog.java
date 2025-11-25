package animals;

public class Dog extends Mammal implements AnimalBehavior {
    private String breed; // Dog-specific field

    public Dog() {
        this("UnnamedDog", 0, 0.0, "brown", "mixed");
    }

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name, "brown");
        this.breed = breed;
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public void eat() {
        System.out.println(getName() + " the " + breed + " dog wags and eats dog food.");
    }

    @Override
    public String getVoice() {
        return "Woof!";
    }

    public void fetch(String item) {
        System.out.println(getName() + " fetches the " + item + " happily.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + String.format(", breed='%s'}", breed);
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " the dog sleeps curled up.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " runs quickly.");
    }

}
