public class Elephant extends Animals {

    public Elephant(String name, String age) {
        super(name,age);
    }

    @Override
    public String getAnimalInfo() {
        String animalInfo = "Added new Elephant with name " + name + " aged " + age + ".";
        return animalInfo;
    }
}
