public class Lion extends Animals {

    public Lion (String name, String age) {
        super(name, age);
    }

    @Override
    public String getAnimalInfo() {
        String animalInfo = "Added new Lion with name " + name + " aged " + age + ".";
        return animalInfo;
    }
}
