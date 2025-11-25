package animals;

public class Pigeon extends Bird implements AnimalBehavior {
    private String species; // Pigeon-specific field

    public Pigeon() {
        this("UnnamedPigeon", 0, 0.0, "gray", "rock pigeon");
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "gray");
        this.species = species;
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public void eat() {
        System.out.println(getName() + " the pigeon pecks at breadcrumbs.");
    }

    @Override
    public String getVoice() {
        return "coo";
    }

    public void findHome() {
        System.out.println(getName() + " uses homing instinct to find its way home.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + String.format(", species='%s'}", species);
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " the pigeon sleeps on a branch.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " flies gracefully.");
    }

}
