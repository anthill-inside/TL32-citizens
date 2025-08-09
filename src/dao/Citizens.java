package dao;

import model.Person;

public interface Citizens {
    boolean addPerson(Person person);
    boolean remove(int id);
    Person find(int id);
    Iterable<Person> find(int minAge,int maxAge);
    Iterable<Person> find(String lastName);

    Iterable<Person> getAllPersonsSortedByAge();
    Iterable<Person> getAllPersonsSortedById();
    Iterable<Person> getAllPersonsSortedByLastName();

    int size();
}
