package tests;

import dao.Citizens;
import dao.CitizensImpl;
import model.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CitizensTest {
    Citizens citizens;
    Person[] people;
    Person[] people2;

    @BeforeEach
    void init(){
        people = new Person[] {
                new Person(16, "Database", "Jones", LocalDate.of(1981, 9, 12)),
                new Person(17, "Allison", "Taylor", LocalDate.of(1982, 1, 19)),
                new Person(18, "Wendell", "Borton", LocalDate.of(1981, 5, 3)),
                new Person(19, "Üter", "Zörker", LocalDate.of(1981, 12, 10)),
                new Person(20, "Janey", "Powell", LocalDate.of(1981, 2, 27))
        };

        people2 = new Person[] {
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
                new Person(15, "Terri", "Mackleberry", LocalDate.of(1981, 6, 6))
        };
        citizens = new CitizensImpl(Arrays.asList(people));

    }



    @Test
    void addPerson() {
        int oldSize = citizens.size();

        assertNull(citizens.find(people2[1].getId()));
        assertTrue(citizens.addPerson(people2[1]));
        assertEquals(people2[1],citizens.find(people2[1].getId()));

        assertEquals(oldSize+1, citizens.size());
        assertFalse(citizens.addPerson(people2[1]));

    }

    @Test
    void remove() {

        assertEquals(people[1],citizens.find(people[1].getId()));
        assertTrue(citizens.remove(people[1].getId()));
        assertNull(citizens.find(people[1].getId()));

        assertFalse(citizens.remove(people[1].getId()));
    }

    @Test
    void findById() {
    }

    @Test
    void findByAge() {
    }

    @Test
    void findByLastName() {
    }





    @Test
    void getAllPersonsSortedByAge() {
    }

    @Test
    void getAllPersonsSortedById() {
    }

    @Test
    void getAllPersonsSortedByLastName() {
    }
}