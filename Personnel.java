public class Personnel extends Persons {

    public Personnel(String name, String ID) {
        super(name, ID);
    }

    @Override
    public String getPersonInfo() {
        String personInfo = "Added new Personnel with id " + ID + " and name " + name + ".";
        return personInfo;
    }
}
