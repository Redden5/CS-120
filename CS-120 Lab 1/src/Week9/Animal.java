package Week9;

import java.util.ArrayList;

/**
 * This program creates the "Animal" object, and creates different
 * methods that can be used with it and it's attributes.
 */
public class Animal {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String type;

    private String species;

    public void setHungerLevel(String hungerLevel) {
        this.hungerLevel = hungerLevel;
    }

    private String hungerLevel;

    private double weight;

    private double minWeight;

    private double maxWeight;

    public String getHealthStatus() {
        return healthStatus;
    }

    private String healthStatus;

    /**
     * This is the constructor for the Animal object.
     * @param name Name of the animal
     * @param type Type of the animal
     * @param species What species it is.
     * @param hungerLevel How hungry the animal is.
     * @param weight How much it weighs.
     * @param minWeight The least the animal can weigh and be healthy.
     * @param maxWeight The most the animal can weigh and be healthy.
     * @param healthStatus Healthy or not healthy.
     */
    public Animal (String name, String type, String species,
                   String hungerLevel, double weight,
                    double minWeight, double maxWeight, String healthStatus) {
        this.name = name;
        this.type = type;
        this.species = species;
        this.hungerLevel = hungerLevel;
        this.weight = weight;
        this.minWeight = minWeight;
        this.maxWeight = maxWeight;
        this.healthStatus = healthStatus;

    }

    /**
     * This is a copy constructor of the Animal object.
     * @param other This is the new Animal object.
     */
    public Animal (Animal other) {
        this.name = other.name;
        this.type = other.type;
        this.species = other.species;
        this.hungerLevel = other.hungerLevel;
        this.weight = other.weight;
        this.minWeight = other.minWeight;
        this.maxWeight = other.maxWeight;
        this.healthStatus = other.healthStatus;
    }

    /**
     * This method "feeds" the animal and makes them not hungry.
     * @param food What food they are being fed.
     * @return Tells the user that the animal has been fed.
     */
    public  String feedAnimal(String food) {
        if(hungerLevel.equalsIgnoreCase("Hungry")) {
            setHungerLevel("Not hungry");
            return "You fed " + food + " to " + name;
        } else {
            return name + " is Not hungry and cannot eat right now.";
        }
    }

    /**
     * This method checks what an animal's hungerLevel is.
     * @return hungerLevel
     */
    public String checkHungerLevel() {
        return name + " is " + hungerLevel;
    }

    /**
     * This method compares the animal's weight to their species'
     * min and max weight.
     * @return Tells the user if they are healthy, overweight,
     * or underweight.
     */
    public String weightCheck() {
        if (weight > maxWeight) {
            return name + " is overweight.";
        } else if (weight < minWeight) {
            return name + " is underweight";
        } else {
            return name + " is a healthy weight.";
        }
    }

    /**
     * This method compares 2 different Animal objects to see if
     * they are the same based on their name and type.
     * @param animal1 Animal being compared to the calling animal.
     * @return Tell the user if the animals are the same or not.
     */
    public String equalityCheck(Animal animal1) {
        if (name.equals(animal1.name)) {
            if (type.equals(animal1.type)) {
                return "These are the same animal.";
            } else {
                return "These are not the same animal.";
            }
        } else {
            return "These are not the same animal.";
        }
    }

    /**
     * This method overrides the built in toString method
     * to allow us to print the actual name of the animal
     * and not the memory location.
     * @return The animal's name.
     */
    @Override
    public String toString() {
        return getName();
    }
}
