package animals;

public class Bird extends Animal {
    private String featherColor; // extra field for Bird

    public Bird() {
        this("UnnamedBird", 0, 0.0, "gray");
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    public String getFeatherColor() { return featherColor; }
    public void setFeatherColor(String featherColor) { this.featherColor = featherColor; }

    @Override
    public void eat() {
        System.out.println(getName() + " pecks at seeds and fruit.");
    }

    @Override
    public String getVoice() {
        return "chirp";
    }

    public void fly() {
        System.out.println(getName() + " spreads its " + featherColor + " feathers and flies.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + String.format(", featherColor='%s'}", featherColor);
    }
}
