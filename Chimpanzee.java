public class Chimpanzee extends Animals{

    public Chimpanzee(String name, String age) {
        super(name, age);
    }

    @Override
    public String getAnimalInfo() {
        String animalInfo = "Added new Chimpanzee with name " + name + " aged " + age  + ".";
        return animalInfo;
    }
}
