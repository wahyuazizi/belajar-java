//
//Buatlah:
//
//Class dengan nama Person dengan attribute:
//String name
//Arraylist<Person> friends
//
//
//Requirement:
//1. Kelas bisa membuat object person
//2. Buatlah method untuk menambahkan teman
//3. Mencari mutual friend, dimana jika person A menambahkan teman berupa person B dan C
// kemudian person D menambahkan teman berupa person B dan F,
// ketika A melakukan getmutual friends ke D akan menghasilkan Person B.
//
//
//Challenge dipush di Git subgroup challenge dengan nama repo challenge-mutual-friends.

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Person {
    protected String name;
    protected ArrayList<Person> friends;


    public Person(String name) {
        this.name = name;
        this.friends = new ArrayList<>();
    }

    public Person() {
        this.friends = new ArrayList<>();
    }

    public void addFriends(Person friend) {
        friends.add(friend);
    }

    public List<Person> getMutualFriends(Person teman) {
        List<Person> mutualFriends = new ArrayList<>();
        for (Person friend : friends) {
            if(teman.friends.contains(friend)) {
                mutualFriends.add(friend);
            }
        }

        return mutualFriends;
    }


    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", friends=" + friends +
                '}';
    }
}
