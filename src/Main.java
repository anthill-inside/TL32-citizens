import dao.CitizensImpl;
import model.Person;

import java.awt.*;
import java.time.LocalDate;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Person person = new Person(1, "Vika", "Gorbulin", LocalDate.of( 1993 , 5 , 16 ) );
        System.out.println(person.getAge());
        Arrays.asList(person);
        CitizensImpl citizens = new CitizensImpl(Arrays.asList(person));

        Person[] people = new Person[] {
                new Person(1, "Homer", "Simpson", LocalDate.of(1956, 5, 12)),
                new Person(2, "Marge", "Simpson", LocalDate.of(1959, 3, 19)),
                new Person(3, "Bart", "Simpson", LocalDate.of(1980, 4, 1)),
                new Person(4, "Lisa", "Simpson", LocalDate.of(1982, 5, 9)),
                new Person(5, "Maggie", "Simpson", LocalDate.of(1988, 8, 16)),
                new Person(6, "Abe", "Simpson", LocalDate.of(1920, 9, 25)),
                new Person(7, "Milhouse", "Van Houten", LocalDate.of(1980, 7, 1)),
                new Person(8, "Ned", "Flanders", LocalDate.of(1955, 2, 11)),
                new Person(9, "Montgomery", "Burns", LocalDate.of(1900, 9, 15)),
                new Person(10, "Waylon", "Smithers", LocalDate.of(1960, 4, 15)),
                new Person(11, "Nelson", "Muntz", LocalDate.of(1980, 10, 17)),
                new Person(12, "Ralph", "Wiggum", LocalDate.of(1981, 3, 4)),
                new Person(13, "Martin", "Prince", LocalDate.of(1980, 11, 21)),
                new Person(14, "Sherri", "Mackleberry", LocalDate.of(1981, 6, 6)),
                new Person(15, "Terri", "Mackleberry", LocalDate.of(1981, 6, 6)),
                new Person(16, "Database", "Jones", LocalDate.of(1981, 9, 12)),
                new Person(17, "Allison", "Taylor", LocalDate.of(1982, 1, 19)),
                new Person(18, "Wendell", "Borton", LocalDate.of(1981, 5, 3)),
                new Person(19, "Üter", "Zörker", LocalDate.of(1981, 12, 10)),
                new Person(20, "Janey", "Powell", LocalDate.of(1981, 2, 27))
        };
//        System.out.println(citizens);
        for(Person p:people){
            citizens.addPerson(p);
        }
//       displayCitizens(citizens);

//        citizens.remove(1);
//        System.out.println(citizens.getAllPersonsSortedById());
        System.out.println(citizens.find(35,42));
        System.out.println(citizens.find("Gor"));

        return;
    }
    static void displayCitizens(CitizensImpl citizens){

        Iterable<Person> listId = citizens.getAllPersonsSortedById();
        Iterable<Person> listAge = citizens.getAllPersonsSortedByAge();
        Iterable<Person> listLastName = citizens.getAllPersonsSortedByLastName();
        System.out.println("By Id:");
        for(Person p:listId){
            System.out.println(p.getId());
        }
        System.out.println();
        System.out.println("By Age:");
        for(Person p:listAge){
            System.out.println(p.getAge());
        }
        System.out.println();
        System.out.println("By LastName:");
        for(Person p:listLastName){
            System.out.println(p.getLastName());
        }
        System.out.println();

    }
}