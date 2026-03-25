public class Penguin  extends  Animals{

    public Penguin(String name, String age) {
        super(name, age);
    }

    @Override
    public String getAnimalInfo() {
        String animalInfo = "Added new Penguin with name " + name + " aged " + age + ".";
        return animalInfo;
    }
}
