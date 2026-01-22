import java.util.List;

public class Main {
    public static void main(String[] args) {
        Person personA = new Person("Popp");
        Person personB = new Person("Knuckle Duster");
        Person personC = new Person("Koichi");
        Person personD = new Person("Fat Gum");
        Person personF = new Person("Eraser Head");

//        Person A add b dan c
        personA.addFriends(personB);
        personA.addFriends(personC);

//        Person D add b dan f
        personD.addFriends(personB);
        personD.addFriends(personF);

        System.out.println(personA);
        System.out.println(personD);

        List<Person> mutual = personA.getMutualFriends(personD);
        System.out.println("Mutual Friends A dengan D: " + mutual);



    }
}