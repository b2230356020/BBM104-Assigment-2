public class Visitor extends Persons {

    public Visitor(String name, String ID) {
        super(name, ID);
    }

    @Override
    public String getPersonInfo() {
        String personInfo = "Added new Visitor with id " + ID + " and name " + name + ".";
        return personInfo;
    }
}
