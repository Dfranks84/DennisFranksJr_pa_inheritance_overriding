/*******************************************************************
* Name: Dennis Franks Jr
* Date: 05/10/2026
* Assignment: SDC230 Performance Assessment - Inheritance & Overriding
*
* Cat subclass
*******************************************************************/
public class Cat extends Animal {

    private String Sound;

    public Cat(String name, int legs, String sound) {
        super(name, legs);
        Sound = sound;
    }

    public String getSound() {
        return Sound;
    }

    public void setSound(String sound) {
        Sound = sound;
    }

    @Override
    public void printAnimal() {
        System.out.printf(
            "The Cat's name is %s, it has %d legs and is making a %s sound.%n",
            getName(), getLegs(), Sound
        );
    }
}