package animals;

public class Mammal extends Animal {
    private String furColor; // additional field for Mammal

    public Mammal() {
        this("UnnamedMammal", 0, 0.0, "unknown");
    }

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public Mammal(String name, String furColor) {
        super(name);
        this.furColor = furColor;
    }

    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }

    @Override
    public void eat() {
        System.out.println(getName() + " (mammal) is eating nutritious food.");
    }

    @Override
    public String getVoice() {
        return "mammal-sound";
    }

    public void nurseYoung() {
        System.out.println(getName() + " is nursing its young.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + String.format(", furColor='%s'}", furColor);
    }
}
