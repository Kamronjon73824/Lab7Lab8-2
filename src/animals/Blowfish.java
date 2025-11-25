package animals;

public class Blowfish extends Fish implements AnimalBehavior {
    private boolean isPoisonous; // Blowfish-specific field

    public Blowfish() {
        this("UnnamedBlowfish", 0, 0.0, "saltwater", true);
    }

    public Blowfish(String name, int age, double weight, String waterType, boolean isPoisonous) {
        super(name, age, weight, waterType);
        this.isPoisonous = isPoisonous;
    }

    public Blowfish(String name, boolean isPoisonous) {
        super(name, "saltwater");
        this.isPoisonous = isPoisonous;
    }

    public boolean isPoisonous() { return isPoisonous; }
    public void setPoisonous(boolean poisonous) { isPoisonous = poisonous; }

    @Override
    public void eat() {
        System.out.println(getName() + " nibbles on small invertebrates carefully.");
    }

    @Override
    public String getVoice() {
        return "squeak";
    }

    public void inflate() {
        System.out.println(getName() + " inflates itself as a defense (watch out!).");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + String.format(", isPoisonous=%b}", isPoisonous);
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " the blowfish sleeps while floating.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " swims carefully.");
    }

}
