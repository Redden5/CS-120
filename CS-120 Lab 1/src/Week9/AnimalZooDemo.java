package Week9;

/**
 * This program tests out all the methods from the Animal
 * and Zoo classes.
 */
public class AnimalZooDemo {
    public static void main(String[] args) {

        Zoo zoo1 = new Zoo();
        Zoo zoo2 = new Zoo();

        // Declare 2 new Animal objects
        Animal animal1 = new Animal("Mando ", "Mammal", "Dog", "Hungry",
                                    102, 80, 120,
                                    "Healthy");
        Animal animal2 = new Animal("Harper ", "Mammal", "Dog", "Not hungry",
                135, 80, 120, "Not healthy");


        //Test the addAnimal method
        System.out.println(zoo1.addAnimal(animal1));
        System.out.println(zoo1.addAnimal(animal2));
        System.out.println(zoo1.addAnimal(animal1));

        //Spacer
        System.out.println();

        //Test the checkHunger and feedAnimal methods
        System.out.println(animal1.checkHungerLevel());
        System.out.println(animal1.feedAnimal("Pizza"));
        System.out.println(animal1.checkHungerLevel());
        System.out.println(animal2.feedAnimal("Chicken"));

        //Spacer
        System.out.println();

        //Reset their hunger level for another test
        animal1.setHungerLevel("Hungry");
        animal2.setHungerLevel("Hungry");

        //Spacer
        System.out.println();

        //Test the feedAllAnimals method
        System.out.println(zoo1.feedAllAnimals("Steak"));
        System.out.println(animal1.checkHungerLevel());
        System.out.println(animal2.checkHungerLevel());

        //Spacer
        System.out.println();

        //Test the weightCheck method
        System.out.println(animal1.weightCheck());
        System.out.println(animal2.weightCheck());

        //Spacer
        System.out.println();

        //Test the equalityCheck method
        System.out.println(animal1.equalityCheck(animal2));

        //Spacer
        System.out.println();

        //Test the checkHealth method
        System.out.println(zoo1.checkHealth(animal1));
        System.out.println(zoo1.checkHealth(animal2));

        //Spacer
        System.out.println();

        //Test the transferAnimal method
        System.out.println(zoo1);
        System.out.println(zoo1.transferAnimal(animal1, zoo2));
        System.out.println(zoo1);
        System.out.println(zoo2);

    }
}
