package Week9;

import java.util.ArrayList;

/**
 * This program allows us to store multiple Animal objects
 * in an ArrayList and perform different methods with that ArrayList.
 */
public class Zoo {

    public ArrayList<Animal> getAnimals() {
        return animals;
    }

    protected ArrayList<Animal> animals = new ArrayList<>();

    /**
     * This method adds an Animal object to the ArrayList of animals.
     * @param newAnimal The Animal that will be added.
     * @return The ArrayList with the Animal added.
     */
    public String addAnimal (Animal newAnimal) {
        if (!animals.contains(newAnimal)){
            animals.add(newAnimal);
            return newAnimal.getName() + " has been added to a zoo!";
        }
        return "This animal is already in this zoo.";
    }

    /**
     * This method feeds all the animals.
     * @param food What food they are eating.
     * @return A string confirming they have all been fed.
     */
    public String feedAllAnimals(String food) {
        for (Animal animal : animals) {
            animal.feedAnimal(food);
        }
        return "All animals have been fed!";
    }

    /**
     * This method checks the health status of a given Animal.
     * @param animal The animal's health that is getting checked.
     * @return If they are in this zoo, their health, or tell the
     * user they are not in this zoo.
     */
    public String checkHealth(Animal animal) {
        if (animals.contains(animal)) {
            return "This animal is " + animal.getHealthStatus();
        }
        return "This animal is not in this zoo.";
    }

    /**
     * This method transfers an animal from one zoo to another.
     * @param animal The animal that will be transferred.
     * @param zoo What zoo the animal is being transferred to.
     * @return Confirmation if they are transferred or tell
     * the user that animal is not in a zoo.
     */
    public String transferAnimal (Animal animal, Zoo zoo) {
        if (animals.contains(animal)) {
            zoo.animals.add(animal);
            animals.remove(animal);
            return animal + " has been transferred to another zoo!";
        }
        return animal + " is not in this zoo.";
    }

    /**
     * This method allows us to print the actual elements of the zoo
     * and not the memory location.
     * @return The StringBuilder of each animal converted to a String.
     */
    @Override
    public String toString() {
        StringBuilder zooString = new StringBuilder();
        for (int i = 0; i < animals.size(); i++) {
            zooString.append(animals.get(i));
        }
        return zooString.toString();
    }


}
