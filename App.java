/*******************************************************************
* Name: Dennis Franks Jr
* Date: 05/10/2026
* Assignment: SDC230 Performance Assessment - Inheritance & Overriding
*
* Main application
*******************************************************************/
public class App {

    public static void main(String[] args) {

        // Screenshot #1
        System.out.println("Dennis Franks Jr - Week 5 PA - Inheritance & Overriding");
        System.out.println();

        Animal a = new Animal("Roo", 2);
        Cat c = new Cat("Fluffy", 4, "meow");

        // Screenshot #2
        a.printAnimal();
        c.printAnimal();

        // Update values
        a.setName("Flipper");
        a.setLegs(0);

        c.setName("Garfield");
        c.setLegs(4);
        c.setSound("I'm HUNGRY");

        // Screenshot #3
        a.printAnimal();
        c.printAnimal();
    }
}