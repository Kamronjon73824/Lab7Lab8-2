package animals;

public class Fish extends Animal {
    private String waterType; // e.g., "freshwater" or "saltwater"

    public Fish() {
        this("UnnamedFish", 0, 0.0, "freshwater");
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name, String waterType) {
        super(name);
        this.waterType = waterType;
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }

    @Override
    public void eat() {
        System.out.println(getName() + " nibbles on algae or small pellets.");
    }

    @Override
    public String getVoice() {
        return "blub";
    }

    public void swim() {
        System.out.println(getName() + " swims through the " + waterType + ".");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + String.format(", waterType='%s'}", waterType);
    }
}
