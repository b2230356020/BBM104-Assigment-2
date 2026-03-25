import java.io.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;

public class Main {

    static Map<String, Animals> animals = new TreeMap<>();          // A map to store animal objects, indexed by animal name

    static Map<String, Persons> persons = new TreeMap<>();          // A map to store person objects, indexed by person ID

    static List<String> outputLines = new ArrayList<>();            // A list to store the output lines to be written to the file

    // Method to read animal data from a file
    public static void readAnimals(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            String animalType = parts[0];          // Get the first part as the animal type (e.g., Lion, Elephant, etc.)

            // Create an animal object based on the type and add it to the map
            if (animalType.equals("Lion")) {

                Animals Lion = new Lion(parts[1], parts[2]);

                animals.put(parts[1], Lion);          // Put the Lion object into the animals map, with the name as key

                outputLines.add(Lion.getAnimalInfo());          // Add the animal info to the output list
            }

            else if (animalType.equals("Elephant")) {

                Animals Elephant = new Elephant(parts[1], parts[2]);

                animals.put(parts[1], Elephant);

                outputLines.add(Elephant.getAnimalInfo());
            }

            else if (animalType.equals("Penguin")) {

                Animals Penguin = new Penguin(parts[1], parts[2]);

                animals.put(parts[1], Penguin);

                outputLines.add(Penguin.getAnimalInfo());
            }

            else if (animalType.equals("Chimpanzee")) {

                Animals Chimpanzee = new Chimpanzee(parts[1], parts[2]);

                animals.put(parts[1], Chimpanzee);

                outputLines.add(Chimpanzee.getAnimalInfo());
            }

        }
        br.close();
    }

        // Method to read person data from a file
        public static void readPersons(String filename) throws IOException {

            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                String personType = parts[0];          // Get the first part as the person type (Personnel, Visitor)

                // Create a person object based on the type and add it to the map
                if (personType.equals("Personnel")) {

                    Persons Personnel = new Personnel(parts[1], parts[2]);

                    persons.put(parts[2], Personnel);          // Add the Personnel object to the persons map with the ID as key

                    outputLines.add(Personnel.getPersonInfo());          // Add the person's info to the output list
                }
                else if (personType.equals("Visitor")) {

                    Persons Visitor = new Visitor(parts[1], parts[2]);

                    persons.put(parts[2], Visitor);

                    outputLines.add(Visitor.getPersonInfo());
                }

            }
            br.close();
        }

        // Method to read food stock data from a file and return a FoodCounts object
        public static FoodCounts readFoods(String filename) throws IOException {

            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            double countMeat = 0;          // Variable to track the total amount of meat

            double countFish = 0;          // Variable to track the total amount of fish

            double countPlant = 0;         // Variable to track the total amount of plant-based food

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                // Add the appropriate food amount to the respective total based on the food type
                if (parts[0].equals("Meat")) {

                    countMeat += Double.parseDouble(parts[1]);
                }
                else if (parts[0].equals("Fish")) {

                    countFish += Double.parseDouble(parts[1]);
                }
                else if (parts[0].equals("Plant")) {

                    countPlant += Double.parseDouble(parts[1]);
                }
            }
            br.close();

            return new FoodCounts(countMeat, countFish, countPlant);          // Return the food counts as a FoodCounts object
        }

        // Method to process and display the available food stock
        public static void processListFoodStock(FoodCounts foodCounts) {

            outputLines.add("***********************************");
            outputLines.add("***Processing new Command***");
            outputLines.add("Listing available Food Stock:");

            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);          // Set the decimal format symbols for US locale

            DecimalFormat df = new DecimalFormat("#,##0.000",symbols);            // Format decimal numbers with 3 decimal places

            // Display the amounts of each type of food in the stock
            outputLines.add("Plant: " + df.format(foodCounts.plant) + " kgs");
            outputLines.add("Fish: " + df.format(foodCounts.fish) + " kgs");
            outputLines.add("Meat: " + df.format(foodCounts.meat) + " kgs");
        }

        // Method to handle visitation requests for visitors and personnel
        public static void processVisitation(String ID, String name) {

            outputLines.add("***********************************");
            outputLines.add("***Processing new Command***");

            Persons person = persons.get(ID);          // Get the person object by ID

            Animals animal = animals.get(name);        // Get the animal object by name

            try {
                if (person instanceof Personnel) {          // If the person is a staff member

                    outputLines.add(person.name + " attempts to clean " + animal.name + "'s" + " habitat.");

                    outputLines.add(person.name + " started cleaning " + animal.name + "'s" + " habitat.");

                    // Based on the animal type, display specific cleaning actions
                    if (animal instanceof Lion) {

                        outputLines.add("Cleaning " + animal.name + "'s" + " habitat: " + "Removing bones and refreshing sand.");
                    }
                    else if (animal instanceof Elephant) {

                        outputLines.add("Cleaning " + animal.name + "'s" + " habitat: " + "Washing the water area.");
                    }
                    else if (animal instanceof Penguin) {

                        outputLines.add("Cleaning " + animal.name + "'s" + " habitat: " + "Replenishing ice and scrubbing walls.");
                    }
                    else if (animal instanceof Chimpanzee) {

                        outputLines.add("Cleaning " + animal.name + "'s" + " habitat: " + "Sweeping the enclosure and replacing branches.");
                    }
                }
                else if (person instanceof Visitor) {          // If the person is a visitor

                    outputLines.add(person.name + " tried  to register for a visit to " + animal.name + ".");

                    outputLines.add(person.name + " successfully visited " + animal.name + ".");
                }
            }
            catch (NullPointerException e) {          // Catch error when an animal with the given name doesn't exist

                outputLines.add(person.name + " attempts to clean " + name + "'s habitat.");

                outputLines.add("Error: There are no animals with the name " + name + ".");
            }
        }

        // Method to process the feeding commands for animals
        public static void processFeed(String ID, String name, String numberofmeals, FoodCounts foodCounts) {

            outputLines.add("***********************************");
            outputLines.add("***Processing new Command***");

            Persons person = persons.get(ID);          // Get the person object by ID

            Animals animal = animals.get(name);        // Get the animal object by name

            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);          // Set the decimal format symbols for US locale

            DecimalFormat df = new DecimalFormat("#,##0.000",symbols);            // Format decimal numbers with 3 decimal places

            try {
                if (person instanceof Personnel) {          // If the person is staff

                    outputLines.add(person.name + " attempts to feed " + animal.name + ".");

                    // Handle the feeding process based on the animal type (e.g., Lion, Elephant, Penguin, etc.)
                    if (animal instanceof Lion) {

                        double requiredMeatAmount = (4.75 + 0.05 * Double.parseDouble(animal.age)) * Double.parseDouble(numberofmeals);

                        if (requiredMeatAmount > foodCounts.meat) {          // Check if there is enough meat

                            throw new Foodexception("Error: Not enough Meat");
                        }
                        else  {

                            outputLines.add(animal.name + " has been given " + df.format(requiredMeatAmount) + " kgs of meat");

                            foodCounts.meat -= requiredMeatAmount;          // Deduct the given amount of meat from stock
                        }
                    }
                    else if (animal instanceof Elephant) {

                        double requiredPlantAmount = (9.7 + 0.015 * Double.parseDouble(animal.age)) * Double.parseDouble(numberofmeals);

                        if (requiredPlantAmount > foodCounts.plant) {          // Check if there is enough plant food

                            throw new Foodexception("Error: Not enough Plant");
                        }
                        else  {

                            outputLines.add(animal.name + " has been given " + df.format(requiredPlantAmount) + " kgs assorted fruits and hay");

                            foodCounts.plant -= requiredPlantAmount;          // Deduct the given amount of plant food from stock
                        }
                    }
                    else if (animal instanceof Penguin) {

                        double requiredFishAmount = (2.84 + 0.04 * Double.parseDouble(animal.age)) * Double.parseDouble(numberofmeals);

                        if (requiredFishAmount > foodCounts.fish) {          // Check if there is enough fish

                            throw new Foodexception("Error: Not enough Fish");
                        }
                        else  {

                            outputLines.add(animal.name + " has been given " + df.format(requiredFishAmount) + " kgs of various kinds of fish");

                            foodCounts.fish -= requiredFishAmount;          // Deduct the given amount of fish from stock
                        }
                    }
                    else if (animal instanceof Chimpanzee){

                        double requiredMeatAmount = (2.875 + 0.0125 * Double.parseDouble(animal.age)) * Double.parseDouble(numberofmeals);

                        double requiredPlantAmount = (2.875 + 0.0125 * Double.parseDouble(animal.age)) * Double.parseDouble(numberofmeals);

                        // Check if there is enough meat and plant food for the chimpanzee
                        if (requiredPlantAmount > foodCounts.meat || (requiredPlantAmount > foodCounts.plant)) {

                            if(requiredMeatAmount > foodCounts.meat  && requiredPlantAmount <= foodCounts.plant) {

                                throw new Foodexception("Error: Not enough Meat");
                            }
                            else if (requiredMeatAmount <= foodCounts.meat  && requiredPlantAmount > foodCounts.plant) {

                                throw new Foodexception("Error: Not enough Plant");
                            }
                            else {

                                throw new Foodexception("Error: Not enough Meat and Plant");
                            }
                        }
                        else  {

                            outputLines.add(animal.name + " has been given " + df.format(requiredMeatAmount) + " kgs of meat and " + df.format(requiredPlantAmount) + " kgs of leaves");

                            foodCounts.meat -= requiredMeatAmount;          // Deduct meat from stock

                            foodCounts.plant -= requiredPlantAmount;        // Deduct plant food from stock
                        }
                    }
                }
                else if (person instanceof Visitor){          // If the person is a visitor, they don't have the authority to feed animals

                    outputLines.add(person.name + " tried to feed " + animal.name);

                    throw new Myexception();          // Throw an exception for visitors attempting to feed animals
                }
                else {

                    throw new Exception();
                }
            }
            catch (Myexception e) {

                outputLines.add("Error: Visitors do not have the authority to feed animals.");
            }
            catch (Foodexception e) {

                outputLines.add(e.getMessage());          // If there's not enough food, display the error message
            }
            catch (NumberFormatException e) {             // Catch and handle number formatting errors

                outputLines.remove(outputLines.size() - 1);

                outputLines.add("Error processing command: Feed Animal," + person.ID + "," + animal.name + "," + numberofmeals);

                outputLines.add("Error:For input string: " + '"' + numberofmeals + '"');
            }
            catch (Exception e) {

                outputLines.add("Error: There are no visitors or personnel with the id " + ID);
            }
        }

        // Processes commands from the given file and executes appropriate actions
        public static void processCommands(String filename, FoodCounts foodCounts) throws IOException {

            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                String command = parts[0];          // First element indicates the type of command

                // Execute corresponding action based on the command type
                switch (command) {

                    case "Animal Visitation":

                        // If command is visitation, process a visitor or personnel visiting an animal
                        processVisitation(parts[1], parts[2]);
                        break;

                    case "Feed Animal":

                        // If command is feeding, process feeding the specified animal
                        processFeed(parts[1], parts[2], parts[3], foodCounts);
                        break;

                    case "List Food Stock":

                        // If command is to list food stock, show the available stock
                        processListFoodStock(foodCounts);
                        break;

                    default:
                        break;
                }

            }
            br.close();
        }

        // Writes the result to the given output file
        public static void writeOutput(String filename) throws IOException {

            BufferedWriter bw = new BufferedWriter(new FileWriter(filename));

            for (String s : outputLines) {
                bw.write(s);
                bw.newLine();
            }
            bw.close();
        }

    public static void main(String[] args) {

        try {
            // Start of initialization process
            outputLines.add("***********************************");
            outputLines.add("***Initializing Animal information***");

            readAnimals(args[0]);          // Read animal information from file

            outputLines.add("***********************************");
            outputLines.add("***Initializing Visitor and Personnel information***");

            readPersons(args[1]);          // Read personnel and visitor information

            outputLines.add("***********************************");
            outputLines.add("***Initializing Food Stock***");

            FoodCounts foodCounts = readFoods(args[2]);          // Read food stock data

            // Setup decimal formatting for consistent number format
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);

            DecimalFormat df = new DecimalFormat("#,##0.000",symbols);

            // Display initial food stock in formatted style
            outputLines.add("There are " + df.format(foodCounts.meat) + " kg of Meat in stock");
            outputLines.add("There are " + df.format(foodCounts.fish) + " kg of Fish in stock");
            outputLines.add("There are " + df.format(foodCounts.plant) + " kg of Plant in stock");

            // Process each command from the command file (Feed, Visit, List)
            processCommands(args[3], foodCounts);

            // Write the full output to a file
            writeOutput(args[4]);
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }
}